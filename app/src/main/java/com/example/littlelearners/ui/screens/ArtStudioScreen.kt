package com.example.littlelearners.ui.screens

import android.Manifest
import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Paint
import android.graphics.RectF
import android.media.MediaScannerConnection
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Undo
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.example.littlelearners.ui.theme.ColorArt
import com.example.littlelearners.ui.theme.SuccessGreen
import java.io.File
import java.io.FileOutputStream

private data class ArtStroke(
    val points: List<Offset>,
    val color: Color,
    val width: Float
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ArtStudioScreen(
    onSpeak: (String) -> Unit,
    onPlaySuccess: () -> Unit,
    onArtworkSaved: () -> Unit
) {
    val context = LocalContext.current
    val drawingsDir = remember { File(context.filesDir, "drawings").apply { mkdirs() } }

    var studioMode by remember { mutableStateOf("free") } // "free", "coloring", "dots", "challenge"
    var coloringTemplate by remember { mutableStateOf("Butterfly") }
    val challenges = listOf(
        "Draw a happy yellow Sun and green Tree!",
        "Color a friendly Rocket flying to the stars!",
        "Connect the dots 1–5 to reveal a Star!",
        "Draw your favorite Animal friend!"
    )
    var challengeIdx by remember { mutableIntStateOf(0) }

    val brushPalette = listOf(
        Color(0xFFE53935), Color(0xFFFF8F00), Color(0xFFFDD835),
        Color(0xFF43A047), Color(0xFF1E88E5), Color(0xFF8E24AA),
        Color(0xFFEC407A), Color(0xFF5D4037), Color(0xFF212121)
    )
    var activeColor by remember { mutableStateOf(brushPalette[4]) }
    var isEraser by remember { mutableStateOf(false) }
    var brushSize by remember { mutableFloatStateOf(14f) }

    val strokes = remember { mutableStateListOf<ArtStroke>() }
    val activeStrokePoints = remember { mutableStateListOf<Offset>() }
    var canvasSize by remember { mutableStateOf(IntSize(600, 420)) }
    var connectedDotCount by remember(studioMode) { mutableIntStateOf(0) }
    var savedMessage by remember { mutableStateOf<String?>(null) }
    var savedGalleryUri by remember { mutableStateOf<Uri?>(null) }

    var savedFiles by remember {
        mutableStateOf(drawingsDir.listFiles()?.sortedByDescending { it.lastModified() }.orEmpty())
    }

    fun renderCanvasBitmap(): Bitmap {
        val w = canvasSize.width.coerceAtLeast(300)
        val h = canvasSize.height.coerceAtLeast(240)
        val cx = w / 2f
        val cy = h / 2f
        val bmp = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
        val c = android.graphics.Canvas(bmp)
        c.drawColor(android.graphics.Color.WHITE)

        val paint = Paint().apply {
            style = Paint.Style.STROKE
            strokeCap = Paint.Cap.ROUND
            strokeJoin = Paint.Join.ROUND
            isAntiAlias = true
        }
        strokes.forEach { st ->
            if (st.points.size > 1) {
                paint.color = st.color.toArgb()
                paint.strokeWidth = st.width
                val p = android.graphics.Path()
                p.moveTo(st.points.first().x, st.points.first().y)
                st.points.drop(1).forEach { p.lineTo(it.x, it.y) }
                c.drawPath(p, paint)
            }
        }

        if (studioMode == "coloring") {
            paint.color = android.graphics.Color.rgb(55, 71, 79)
            paint.strokeWidth = 6f
            when (coloringTemplate) {
                "Butterfly" -> {
                    c.drawOval(RectF(cx - 140f, cy - 110f, cx - 20f, cy), paint)
                    c.drawOval(RectF(cx + 20f, cy - 110f, cx + 140f, cy), paint)
                    c.drawOval(RectF(cx - 120f, cy, cx - 20f, cy + 95f), paint)
                    c.drawOval(RectF(cx + 20f, cy, cx + 120f, cy + 95f), paint)
                    c.drawOval(RectF(cx - 18f, cy - 90f, cx + 18f, cy + 90f), paint)
                }
                "House" -> {
                    c.drawRect(cx - 120f, cy - 20f, cx + 120f, cy + 140f, paint)
                    val roof = android.graphics.Path().apply {
                        moveTo(cx, cy - 140f)
                        lineTo(cx + 150f, cy - 20f)
                        lineTo(cx - 150f, cy - 20f)
                        close()
                    }
                    c.drawPath(roof, paint)
                    c.drawRect(cx - 35f, cy + 40f, cx + 35f, cy + 140f, paint)
                }
                "Rocket" -> {
                    c.drawOval(RectF(cx - 55f, cy - 140f, cx + 55f, cy + 90f), paint)
                    c.drawCircle(cx, cy - 40f, 28f, paint)
                }
                else -> {
                    c.drawCircle(cx, cy, 38f, paint)
                    for (angle in 0 until 360 step 60) {
                        val rad = angle * Math.PI / 180.0
                        val px = cx + (72f * kotlin.math.cos(rad)).toFloat()
                        val py = cy + (72f * kotlin.math.sin(rad)).toFloat()
                        c.drawCircle(px, py, 36f, paint)
                    }
                }
            }
        }

        if (studioMode == "dots") {
            val dotPts = listOf(
                Offset(cx, cy - 120f),
                Offset(cx + 115f, cy - 30f),
                Offset(cx + 75f, cy + 110f),
                Offset(cx - 75f, cy + 110f),
                Offset(cx - 115f, cy - 30f)
            )
            paint.color = ColorArt.toArgb()
            paint.strokeWidth = 8f
            for (i in 0 until connectedDotCount.coerceAtMost(dotPts.size - 1)) {
                c.drawLine(dotPts[i].x, dotPts[i].y, dotPts[i + 1].x, dotPts[i + 1].y, paint)
            }
            if (connectedDotCount >= dotPts.size) {
                c.drawLine(dotPts.last().x, dotPts.last().y, dotPts.first().x, dotPts.first().y, paint)
            }
        }
        return bmp
    }

    fun performSaveToPhotosGallery() {
        val bmp = renderCanvasBitmap()
        val timestamp = System.currentTimeMillis()

        // 1. Always save a thumbnail copy in app storage for immediate preview
        val internalFile = File(drawingsDir, "art_$timestamp.png")
        FileOutputStream(internalFile).use { out ->
            bmp.compress(Bitmap.CompressFormat.PNG, 95, out)
        }
        savedFiles = drawingsDir.listFiles()?.sortedByDescending { it.lastModified() }.orEmpty()

        // 2. Save directly to device Photos / Pictures Gallery via MediaStore
        val galleryUri = saveBitmapToDeviceGallery(context, bmp, "LittleLearnersArt_$timestamp.png")
        savedGalleryUri = galleryUri
        savedMessage = if (galleryUri != null) {
            "Saved to Photos Gallery! (Pictures/LittleLearnersHub) 🖼️"
        } else {
            "Artwork saved inside Art Studio! 🎨"
        }
        onPlaySuccess()
        onArtworkSaved()
        onSpeak("Awesome! Your artwork is saved to your Photos gallery!")
    }

    val legacyStorageLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) {
        performSaveToPhotosGallery()
    }

    fun handleSaveArtClick() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q &&
            ContextCompat.checkSelfPermission(context, Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED
        ) {
            legacyStorageLauncher.launch(Manifest.permission.WRITE_EXTERNAL_STORAGE)
        } else {
            performSaveToPhotosGallery()
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Card(shape = RoundedCornerShape(22.dp), colors = CardDefaults.cardColors(containerColor = ColorArt)) {
                Column(modifier = Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("🖌️ Creative Art Studio", style = MaterialTheme.typography.headlineMedium, color = Color.White)
                    Text(
                        "Draw freely, color outlines, connect the dots, and save directly to your Photos Gallery!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.92f)
                    )
                }
            }
        }

        // Mode Chips
        item {
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(
                    "free" to "Free Draw",
                    "coloring" to "Coloring Book",
                    "dots" to "Connect Dots",
                    "challenge" to "Challenge"
                ).forEach { (key, label) ->
                    FilterChip(
                        selected = studioMode == key,
                        onClick = {
                            studioMode = key
                            savedMessage = null
                        },
                        label = { Text(label) },
                        modifier = Modifier.testTag("art_mode_$key")
                    )
                }
            }
        }

        if (studioMode == "coloring") {
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(listOf("Butterfly", "House", "Rocket", "Flower")) { tpl ->
                        FilterChip(
                            selected = coloringTemplate == tpl,
                            onClick = { coloringTemplate = tpl },
                            label = { Text(tpl) }
                        )
                    }
                }
            }
        }

        if (studioMode == "challenge") {
            item {
                Surface(shape = RoundedCornerShape(16.dp), color = MaterialTheme.colorScheme.secondaryContainer, modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(challenges[challengeIdx % challenges.size], modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold)
                        OutlinedButton(onClick = { challengeIdx++ }) { Text("New Idea") }
                    }
                }
            }
        }

        // Interactive Drawing Canvas
        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(310.dp)
                        .background(Color.White)
                        .onSizeChanged { canvasSize = it }
                        .pointerInput(activeColor, isEraser, brushSize, studioMode) {
                            detectDragGestures(
                                onDragStart = { off ->
                                    activeStrokePoints.clear()
                                    activeStrokePoints.add(off)
                                },
                                onDrag = { change, _ ->
                                    change.consume()
                                    activeStrokePoints.add(change.position)
                                },
                                onDragEnd = {
                                    if (activeStrokePoints.isNotEmpty()) {
                                        strokes.add(
                                            ArtStroke(
                                                points = activeStrokePoints.toList(),
                                                color = if (isEraser) Color.White else activeColor,
                                                width = if (isEraser) brushSize * 2.2f else brushSize
                                            )
                                        )
                                        activeStrokePoints.clear()
                                    }
                                }
                            )
                        }
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val w = size.width
                        val h = size.height
                        val cx = w / 2f
                        val cy = h / 2f

                        val drawArtStroke: (List<Offset>, Color, Float) -> Unit = { pts, col, strokeW ->
                            if (pts.size > 1) {
                                val p = Path().apply {
                                    moveTo(pts.first().x, pts.first().y)
                                    pts.drop(1).forEach { lineTo(it.x, it.y) }
                                }
                                drawPath(p, color = col, style = Stroke(width = strokeW, cap = StrokeCap.Round, join = StrokeJoin.Round))
                            }
                        }
                        strokes.forEach { drawArtStroke(it.points, it.color, it.width) }
                        drawArtStroke(activeStrokePoints, if (isEraser) Color.White else activeColor, if (isEraser) brushSize * 2.2f else brushSize)

                        if (studioMode == "coloring") {
                            val outlineColor = Color(0xFF37474F)
                            val outlineStroke = Stroke(width = 6f, cap = StrokeCap.Round, join = StrokeJoin.Round)
                            when (coloringTemplate) {
                                "Butterfly" -> {
                                    drawOval(outlineColor, Offset(cx - 140f, cy - 110f), androidx.compose.ui.geometry.Size(120f, 110f), style = outlineStroke)
                                    drawOval(outlineColor, Offset(cx + 20f, cy - 110f), androidx.compose.ui.geometry.Size(120f, 110f), style = outlineStroke)
                                    drawOval(outlineColor, Offset(cx - 120f, cy), androidx.compose.ui.geometry.Size(100f, 95f), style = outlineStroke)
                                    drawOval(outlineColor, Offset(cx + 20f, cy), androidx.compose.ui.geometry.Size(100f, 95f), style = outlineStroke)
                                    drawOval(outlineColor, Offset(cx - 18f, cy - 90f), androidx.compose.ui.geometry.Size(36f, 180f), style = outlineStroke)
                                }
                                "House" -> {
                                    drawRect(outlineColor, Offset(cx - 120f, cy - 20f), androidx.compose.ui.geometry.Size(240f, 160f), style = outlineStroke)
                                    val roof = Path().apply {
                                        moveTo(cx, cy - 140f)
                                        lineTo(cx + 150f, cy - 20f)
                                        lineTo(cx - 150f, cy - 20f)
                                        close()
                                    }
                                    drawPath(roof, outlineColor, style = outlineStroke)
                                    drawRect(outlineColor, Offset(cx - 35f, cy + 40f), androidx.compose.ui.geometry.Size(70f, 100f), style = outlineStroke)
                                }
                                "Rocket" -> {
                                    drawOval(outlineColor, Offset(cx - 55f, cy - 140f), androidx.compose.ui.geometry.Size(110f, 230f), style = outlineStroke)
                                    drawCircle(outlineColor, 28f, Offset(cx, cy - 40f), style = outlineStroke)
                                }
                                else -> {
                                    drawCircle(outlineColor, 38f, Offset(cx, cy), style = outlineStroke)
                                    for (angle in 0 until 360 step 60) {
                                        val rad = angle * Math.PI / 180.0
                                        val px = cx + (72f * kotlin.math.cos(rad)).toFloat()
                                        val py = cy + (72f * kotlin.math.sin(rad)).toFloat()
                                        drawCircle(outlineColor, 36f, Offset(px, py), style = outlineStroke)
                                    }
                                }
                            }
                        }

                        if (studioMode == "dots") {
                            val dotPts = listOf(
                                Offset(cx, cy - 120f),
                                Offset(cx + 115f, cy - 30f),
                                Offset(cx + 75f, cy + 110f),
                                Offset(cx - 75f, cy + 110f),
                                Offset(cx - 115f, cy - 30f)
                            )
                            for (i in 0 until connectedDotCount.coerceAtMost(dotPts.size - 1)) {
                                drawLine(ColorArt, dotPts[i], dotPts[i + 1], strokeWidth = 8f, cap = StrokeCap.Round)
                            }
                            if (connectedDotCount >= dotPts.size) {
                                drawLine(ColorArt, dotPts.last(), dotPts.first(), strokeWidth = 8f, cap = StrokeCap.Round)
                            }
                            dotPts.forEachIndexed { idx, pt ->
                                drawCircle(
                                    color = if (idx < connectedDotCount) SuccessGreen else Color(0xFF3F51B5),
                                    radius = 16f,
                                    center = pt
                                )
                            }
                        }
                    }

                    if (studioMode == "dots") {
                        Button(
                            onClick = {
                                connectedDotCount = (connectedDotCount + 1) % 6
                                if (connectedDotCount == 5) {
                                    onPlaySuccess()
                                    onSpeak("You connected all the dots into a star!")
                                }
                            },
                            modifier = Modifier.align(Alignment.BottomCenter).padding(10.dp)
                        ) {
                            Text(if (connectedDotCount < 5) "Connect Dot ${connectedDotCount + 1}" else "Reset Dots")
                        }
                    }
                }
            }
        }

        // Color Palette + Brush Size + Save to Photos
        item {
            Card(shape = RoundedCornerShape(18.dp)) {
                Column(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(brushPalette) { col ->
                            val selected = !isEraser && activeColor == col
                            Box(
                                modifier = Modifier
                                    .size(38.dp)
                                    .clip(CircleShape)
                                    .background(col)
                                    .border(if (selected) 3.dp else 1.dp, if (selected) Color.Black else Color.Gray, CircleShape)
                                    .clickable {
                                        isEraser = false
                                        activeColor = col
                                    }
                            )
                        }
                    }

                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("S" to 8f, "M" to 16f, "L" to 26f).forEach { (label, sz) ->
                            FilterChip(
                                selected = brushSize == sz,
                                onClick = { brushSize = sz },
                                label = { Text("Brush $label") }
                            )
                        }
                        FilterChip(
                            selected = isEraser,
                            onClick = { isEraser = !isEraser },
                            label = { Text("🧽 Eraser") }
                        )
                    }

                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(
                            onClick = { if (strokes.isNotEmpty()) strokes.removeAt(strokes.lastIndex) },
                            modifier = Modifier.testTag("art_undo_btn")
                        ) {
                            Icon(Icons.AutoMirrored.Filled.Undo, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Undo")
                        }
                        OutlinedButton(
                            onClick = {
                                strokes.clear()
                                activeStrokePoints.clear()
                                savedMessage = null
                                savedGalleryUri = null
                            },
                            modifier = Modifier.testTag("art_clear_btn")
                        ) {
                            Icon(Icons.Default.Delete, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Clear")
                        }
                        Button(
                            onClick = { handleSaveArtClick() },
                            colors = ButtonDefaults.buttonColors(containerColor = ColorArt),
                            modifier = Modifier.testTag("art_save_btn")
                        ) {
                            Icon(Icons.Default.Save, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Save to Photos")
                        }
                    }

                    savedMessage?.let { msg ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(msg, color = SuccessGreen, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                            savedGalleryUri?.let { uri ->
                                OutlinedButton(
                                    onClick = {
                                        val targetUri = if (uri.scheme == "content") uri else MediaStore.Images.Media.EXTERNAL_CONTENT_URI
                                        val intent = Intent(Intent.ACTION_VIEW).apply {
                                            if (uri.scheme == "content") {
                                                setDataAndType(targetUri, "image/png")
                                            } else {
                                                data = targetUri
                                            }
                                            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                                        }
                                        runCatching { context.startActivity(intent) }
                                    },
                                    modifier = Modifier.testTag("art_open_photos_btn")
                                ) {
                                    Icon(Icons.Default.PhotoLibrary, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text("Open Photos")
                                }
                            }
                        }
                    }
                }
            }
        }

        if (savedFiles.isNotEmpty()) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("🖼️ Saved Artworks (${savedFiles.size})", style = MaterialTheme.typography.titleMedium)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(savedFiles.take(8), key = { it.absolutePath }) { file ->
                            val bmp = remember(file.absolutePath) { BitmapFactory.decodeFile(file.absolutePath) }
                            if (bmp != null) {
                                Card(shape = RoundedCornerShape(14.dp)) {
                                    Image(
                                        bitmap = bmp.asImageBitmap(),
                                        contentDescription = "Saved artwork",
                                        modifier = Modifier.size(110.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun saveBitmapToDeviceGallery(
    context: Context,
    bitmap: Bitmap,
    displayName: String
): Uri? {
    return runCatching {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            val values = ContentValues().apply {
                put(MediaStore.Images.Media.DISPLAY_NAME, displayName)
                put(MediaStore.Images.Media.MIME_TYPE, "image/png")
                put(MediaStore.Images.Media.RELATIVE_PATH, "${Environment.DIRECTORY_PICTURES}/LittleLearnersHub")
                put(MediaStore.Images.Media.IS_PENDING, 1)
            }
            val resolver = context.contentResolver
            val uri = resolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values) ?: return null
            resolver.openOutputStream(uri)?.use { out ->
                bitmap.compress(Bitmap.CompressFormat.PNG, 95, out)
            }
            values.clear()
            values.put(MediaStore.Images.Media.IS_PENDING, 0)
            resolver.update(uri, values, null, null)
            uri
        } else {
            @Suppress("DEPRECATION")
            val picturesDir = File(
                Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES),
                "LittleLearnersHub"
            ).apply { mkdirs() }
            val imageFile = File(picturesDir, displayName)
            FileOutputStream(imageFile).use { out ->
                bitmap.compress(Bitmap.CompressFormat.PNG, 95, out)
            }
            MediaScannerConnection.scanFile(
                context,
                arrayOf(imageFile.absolutePath),
                arrayOf("image/png"),
                null
            )
            Uri.fromFile(imageFile)
        }
    }.getOrNull()
}
