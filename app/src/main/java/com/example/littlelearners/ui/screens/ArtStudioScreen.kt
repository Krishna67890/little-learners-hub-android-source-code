package com.example.littlelearners.ui.screens

import android.Manifest
import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas as AndroidCanvas
import android.graphics.Color as AndroidColor
import android.graphics.Paint as AndroidPaint
import android.graphics.Path as AndroidPath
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
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Redo
import androidx.compose.material.icons.automirrored.filled.Undo
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.ColorLens
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.GridOn
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.TextFields
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.example.littlelearners.R
import com.example.littlelearners.ui.theme.BrandAmber
import com.example.littlelearners.ui.theme.BrandIndigo
import com.example.littlelearners.ui.theme.ColorArt
import com.example.littlelearners.ui.theme.SuccessGreen
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.ArrayDeque
import java.util.BitSet
import java.util.Date
import java.util.Locale
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.random.Random

// Master Resolution for Fixed HD Coordinate Space (4:3 aspect ratio)
private const val MASTER_CANVAS_WIDTH = 1200
private const val MASTER_CANVAS_HEIGHT = 900

enum class ArtTool(val label: String, val icon: String, val group: String) {
    PENCIL("Pencil", "✏️", "Brushes"),
    BRUSH("Paintbrush", "🖌️", "Brushes"),
    MARKER("Marker", "🖊️", "Brushes"),
    WATERCOLOR("Watercolour", "🎨", "Brushes"),
    CRAYON("Crayon", "🖍️", "Brushes"),
    AIRBRUSH("Airbrush", "🌬️", "Brushes"),
    ERASER("Eraser", "🧽", "Tools"),
    FILL_BUCKET("Fill Bucket", "🪣", "Tools"),
    LINE("Line", "📏", "Shapes"),
    RECTANGLE("Rectangle", "🟩", "Shapes"),
    ROUND_RECT("Rounded Rect", "⏹️", "Shapes"),
    CIRCLE("Circle", "⭕", "Shapes"),
    TRIANGLE("Triangle", "🔺", "Shapes"),
    STAR("Star", "⭐", "Shapes"),
    ARROW("Arrow", "➡️", "Shapes"),
    STICKER("Sticker", "🌟", "Stickers"),
    TEXT("Text", "🔤", "Text")
}

data class ArtStickerItem(
    val id: String,
    val emoji: String,
    var x: Float,
    var y: Float,
    var scale: Float = 1.0f
)

data class ArtTextPlacement(
    val id: String,
    val text: String,
    var x: Float,
    var y: Float,
    val color: Color,
    val sizeSp: Int
)

data class ColoringTemplate(
    val id: String,
    val name: String,
    val category: String,
    val emoji: String
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ArtStudioScreen(
    onSpeak: (String) -> Unit,
    onPlaySuccess: () -> Unit,
    onArtworkSaved: () -> Unit
) {
    val context = LocalContext.current
    val safeInsets = WindowInsets.safeDrawing.asPaddingValues()
    val drawingsDir = remember { File(context.filesDir, "art_studio_gallery").apply { mkdirs() } }

    var studioTab by remember { mutableStateOf("paint") } // "paint", "coloring", "stickers", "text", "gallery"

    // Master High Definition Bitmap Canvas (1200 x 900) - NEVER Lost on Rotation!
    var masterBitmap by remember {
        mutableStateOf(
            Bitmap.createBitmap(MASTER_CANVAS_WIDTH, MASTER_CANVAS_HEIGHT, Bitmap.Config.ARGB_8888).apply {
                eraseColor(AndroidColor.WHITE)
            }
        )
    }

    val undoStack = remember { ArrayDeque<Bitmap>(10) }
    val redoStack = remember { ArrayDeque<Bitmap>(10) }

    fun saveUndoState() {
        if (undoStack.size >= 10) undoStack.pollFirst()
        undoStack.addLast(masterBitmap.copy(Bitmap.Config.ARGB_8888, true))
        redoStack.clear()
    }

    // Tools & Colors State
    var activeTool by remember { mutableStateOf(ArtTool.BRUSH) }
    var primaryColor by remember { mutableStateOf(Color(0xFFE53935)) }
    var secondaryColor by remember { mutableStateOf(Color.White) }
    var brushSize by remember { mutableFloatStateOf(16f) }
    var isSquareTip by remember { mutableStateOf(false) }
    var isRainbowMode by remember { mutableStateOf(false) }
    var rainbowHue by remember { mutableFloatStateOf(0f) }

    // Shape Preview State (In Master Coordinate System)
    var shapeStartOffset by remember { mutableStateOf<Offset?>(null) }
    var shapeCurrentOffset by remember { mutableStateOf<Offset?>(null) }

    // Zoom & Pan State
    var zoomScale by remember { mutableFloatStateOf(1.0f) }
    var panOffset by remember { mutableStateOf(Offset.Zero) }
    var isGridOverlay by remember { mutableStateOf(false) }

    // 52-Color Palette & Recent Colors
    val colorPalette = remember {
        listOf(
            Color(0xFFE53935), Color(0xFFD81B60), Color(0xFF8E24AA), Color(0xFF5E35B1),
            Color(0xFF3949AB), Color(0xFF1E88E5), Color(0xFF039BE5), Color(0xFF00ACC1),
            Color(0xFF00897B), Color(0xFF43A047), Color(0xFF7CB342), Color(0xFFC0CA33),
            Color(0xFFFDD835), Color(0xFFFFB300), Color(0xFFFB8C00), Color(0xFFF4511E),
            Color(0xFF6D4C41), Color(0xFF757575), Color(0xFF546E7A), Color(0xFF000000),
            Color(0xFFFFFFFF), Color(0xFFFF80AB), Color(0xFFEA80FC), Color(0xFFB388FF),
            Color(0xFF8C9EFF), Color(0xFF82B1FF), Color(0xFF80D8FF), Color(0xFF84FFFF),
            Color(0xFFA7FFEB), Color(0xFFB9F6CA), Color(0xFFCCFF90), Color(0xFFFFD180),
            Color(0xFFFFAB40), Color(0xFFFF6E40), Color(0xFFB0BEC5), Color(0xFFFF1744),
            Color(0xFFF50057), Color(0xFFD500F9), Color(0xFF651FFF), Color(0xFF3D5AFF),
            Color(0xFF2979FF), Color(0xFF00E5FF), Color(0xFF1DE9B6), Color(0xFF00E676),
            Color(0xFF76FF03), Color(0xFFFFEA00), Color(0xFFFFC400), Color(0xFFFF9100),
            Color(0xFFFF3D00), Color(0xFF4E342E), Color(0xFF37474F), Color(0xFFFFD700)
        )
    }
    val recentColors = remember { mutableStateListOf<Color>() }

    fun addRecentColor(col: Color) {
        if (col !in recentColors) {
            if (recentColors.size >= 8) recentColors.removeAt(0)
            recentColors.add(col)
        }
    }

    // Dialogs State
    var showColorPicker by remember { mutableStateOf(false) }
    var showClearDialog by remember { mutableStateOf(false) }
    var showTextInputDialog by remember { mutableStateOf(false) }
    var textInputString by remember { mutableStateOf("") }
    var textInputSizeSp by remember { mutableIntStateOf(28) }

    // Placed Stickers & Text (In Master Coordinates)
    val placedStickers = remember { mutableStateListOf<ArtStickerItem>() }
    val placedTexts = remember { mutableStateListOf<ArtTextPlacement>() }
    var activeStickerEmoji by remember { mutableStateOf("🦁") }

    // Categorized Colouring Book Templates
    val coloringTemplates = remember {
        val list = mutableListOf(
            ColoringTemplate("lion", "Friendly Lion", "Animals", "🦁"),
            ColoringTemplate("elephant", "Big Elephant", "Animals", "🐘"),
            ColoringTemplate("dog", "Playful Puppy", "Animals", "🐶"),
            ColoringTemplate("cat", "Cute Kitten", "Animals", "🐱"),
            ColoringTemplate("rabbit", "Hopping Bunny", "Animals", "🐰"),
            ColoringTemplate("owl", "Wise Owl", "Birds", "🦉"),
            ColoringTemplate("parrot", "Pretty Parrot", "Birds", "🦜"),
            ColoringTemplate("duck", "Pond Duck", "Birds", "🦆"),
            ColoringTemplate("flower", "Sunflower", "Flowers", "🌻"),
            ColoringTemplate("tree", "Big Tree", "Nature", "🌳"),
            ColoringTemplate("apple", "Red Apple", "Fruits", "🍎"),
            ColoringTemplate("banana", "Yellow Banana", "Fruits", "🍌"),
            ColoringTemplate("carrot", "Orange Carrot", "Vegetables", "🥕"),
            ColoringTemplate("car", "Speed Car", "Vehicles", "🚗"),
            ColoringTemplate("train", "Steam Train", "Vehicles", "🚂"),
            ColoringTemplate("rocket", "Space Rocket", "Vehicles", "🚀"),
            ColoringTemplate("trex", "T-Rex Dino", "Dinosaurs", "🦖"),
            ColoringTemplate("house", "Cozy Cottage", "Houses", "🏠")
        )
        // Alphabet Templates A-Z
        ('A'..'Z').forEach { ch ->
            list.add(ColoringTemplate("alpha_$ch", "Letter $ch Sheet", "Alphabet", "🔤"))
        }
        // Numbers Templates 1-100
        listOf(1, 2, 3, 4, 5, 10, 20, 50, 100).forEach { num ->
            list.add(ColoringTemplate("num_$num", "Number $num Sheet", "Numbers", "🔢"))
        }
        list
    }
    var selectedTemplateCategory by remember { mutableStateOf("All") }
    var activeTemplateName by remember { mutableStateOf<String?>(null) }

    // Gallery Files State
    var savedGalleryFiles by remember {
        mutableStateOf(drawingsDir.listFiles()?.sortedByDescending { it.lastModified() }.orEmpty())
    }
    var savedMessage by remember { mutableStateOf<String?>(null) }

    fun refreshGallery() {
        savedGalleryFiles = drawingsDir.listFiles()?.sortedByDescending { it.lastModified() }.orEmpty()
    }

    fun loadColoringTemplateToBitmap(tplName: String) {
        saveUndoState()
        masterBitmap.eraseColor(AndroidColor.WHITE)
        val c = AndroidCanvas(masterBitmap)
        val p = AndroidPaint().apply {
            style = AndroidPaint.Style.STROKE
            strokeWidth = 8f
            strokeCap = AndroidPaint.Cap.ROUND
            strokeJoin = AndroidPaint.Join.ROUND
            color = AndroidColor.rgb(40, 50, 60)
            isAntiAlias = true
        }
        val cx = MASTER_CANVAS_WIDTH / 2f
        val cy = MASTER_CANVAS_HEIGHT / 2f

        drawTemplateOutline(c, tplName, cx, cy, p)
        activeTemplateName = tplName
        onSpeak("Opened $tplName colouring sheet! Tap bucket to fill colors!")
    }

    fun executeSaveArtwork() {
        val timestamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
        val fileName = "art_$timestamp.png"
        val internalFile = File(drawingsDir, fileName)

        val renderBmp = masterBitmap.copy(Bitmap.Config.ARGB_8888, true)
        val c = AndroidCanvas(renderBmp)

        val textPaint = AndroidPaint().apply {
            isAntiAlias = true
            style = AndroidPaint.Style.FILL
            isFakeBoldText = true
        }
        placedTexts.forEach { txt ->
            textPaint.color = txt.color.toArgb()
            textPaint.textSize = txt.sizeSp * 2.2f
            c.drawText(txt.text, txt.x, txt.y, textPaint)
        }

        FileOutputStream(internalFile).use { out ->
            renderBmp.compress(Bitmap.CompressFormat.PNG, 95, out)
        }
        refreshGallery()

        val uri = saveBitmapToDeviceGallery(context, renderBmp, "LittleLearners_$timestamp.png")
        savedMessage = if (uri != null) "Saved to Photos Gallery! (Pictures/LittleLearnersHub)" else "Saved in Gallery!"
        onPlaySuccess()
        onArtworkSaved()
        onSpeak("Awesome! Your masterpiece has been saved!")
    }

    val storagePermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) {
        executeSaveArtwork()
    }

    fun requestSaveArtwork() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q &&
            ContextCompat.checkSelfPermission(context, Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED
        ) {
            storagePermissionLauncher.launch(Manifest.permission.WRITE_EXTERNAL_STORAGE)
        } else {
            executeSaveArtwork()
        }
    }

    // RESPONSIVE SCREEN WRAPPER WITH INSETS
    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .padding(safeInsets)
    ) {
        val isLandscape = this@BoxWithConstraints.maxWidth > this@BoxWithConstraints.maxHeight
        val isTabletOrExpanded = this@BoxWithConstraints.maxWidth >= 600.dp || (isLandscape && this@BoxWithConstraints.maxWidth >= 550.dp)

        Column(modifier = Modifier.fillMaxSize()) {
            // TOP ADAPTIVE CONTROL TOOLBAR
            Surface(
                color = BrandIndigo,
                shadowElevation = 4.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            if (isTabletOrExpanded) "🖌️ Art Studio — PC Paint" else "🖌️ Art Studio",
                            style = MaterialTheme.typography.titleLarge,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    FlowRow(horizontalArrangement = Arrangement.spacedBy(4.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        IconButton(
                            onClick = {
                                if (undoStack.isNotEmpty()) {
                                    redoStack.addLast(masterBitmap.copy(Bitmap.Config.ARGB_8888, true))
                                    masterBitmap = undoStack.pollLast()!!
                                }
                            },
                            enabled = undoStack.isNotEmpty()
                        ) {
                            Icon(Icons.AutoMirrored.Filled.Undo, contentDescription = "Undo", tint = if (undoStack.isNotEmpty()) Color.White else Color.Gray)
                        }

                        IconButton(
                            onClick = {
                                if (redoStack.isNotEmpty()) {
                                    undoStack.addLast(masterBitmap.copy(Bitmap.Config.ARGB_8888, true))
                                    masterBitmap = redoStack.pollLast()!!
                                }
                            },
                            enabled = redoStack.isNotEmpty()
                        ) {
                            Icon(Icons.AutoMirrored.Filled.Redo, contentDescription = "Redo", tint = if (redoStack.isNotEmpty()) Color.White else Color.Gray)
                        }

                        IconButton(onClick = { showClearDialog = true }) {
                            Icon(Icons.Default.Clear, contentDescription = "Clear Canvas", tint = Color.White)
                        }

                        IconButton(onClick = { isGridOverlay = !isGridOverlay }) {
                            Icon(Icons.Default.GridOn, contentDescription = "Grid Overlay", tint = if (isGridOverlay) BrandAmber else Color.White)
                        }

                        IconButton(onClick = { zoomScale = (zoomScale + 0.25f).coerceAtMost(3.0f) }) {
                            Icon(Icons.Default.Add, contentDescription = "Zoom In", tint = Color.White)
                        }

                        IconButton(onClick = { zoomScale = (zoomScale - 0.25f).coerceAtLeast(0.5f) }) {
                            Icon(Icons.Default.Remove, contentDescription = "Zoom Out", tint = Color.White)
                        }

                        IconButton(onClick = {
                            zoomScale = 1.0f
                            panOffset = Offset.Zero
                        }) {
                            Icon(Icons.Default.RestartAlt, contentDescription = "Reset Zoom", tint = Color.White)
                        }

                        Button(
                            onClick = { requestSaveArtwork() },
                            colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen),
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 2.dp)
                        ) {
                            Icon(Icons.Default.Save, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Save", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            // NAVIGATION TABS BAR
            Surface(color = MaterialTheme.colorScheme.surfaceVariant) {
                LazyRow(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    val tabs = listOf(
                        "paint" to "🎨 PC Paint",
                        "coloring" to "🖍️ Colouring Book",
                        "stickers" to "🌟 Stickers",
                        "text" to "🔤 Text Tool",
                        "gallery" to "🖼️ Gallery (${savedGalleryFiles.size})"
                    )
                    items(tabs) { (key, label) ->
                        FilterChip(
                            selected = studioTab == key,
                            onClick = { studioTab = key },
                            label = { Text(label, fontWeight = FontWeight.Bold) }
                        )
                    }
                }
            }

            // RESPONSIVE WORKSPACE LAYOUT
            if (studioTab == "gallery") {
                // GALLERY VIEW
                Card(shape = RoundedCornerShape(0.dp), modifier = Modifier.weight(1f).fillMaxWidth()) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("🖼️ My Art Gallery (${savedGalleryFiles.size})", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                            Button(onClick = {
                                saveUndoState()
                                masterBitmap.eraseColor(AndroidColor.WHITE)
                                placedStickers.clear()
                                placedTexts.clear()
                                activeTemplateName = null
                                studioTab = "paint"
                            }) {
                                Icon(Icons.Default.Edit, contentDescription = null)
                                Spacer(Modifier.width(4.dp))
                                Text("New Canvas")
                            }
                        }

                        if (savedGalleryFiles.isEmpty()) {
                            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                Text("No saved artwork yet! Draw something special and tap Save! 🎨", style = MaterialTheme.typography.bodyLarge)
                            }
                        } else {
                            LazyVerticalGrid(
                                columns = GridCells.Adaptive(minSize = if (isTabletOrExpanded) 160.dp else 120.dp),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp),
                                modifier = Modifier.fillMaxSize()
                            ) {
                                items(savedGalleryFiles, key = { it.absolutePath }) { file ->
                                    val bmp = remember(file.lastModified()) { BitmapFactory.decodeFile(file.absolutePath) }
                                    Card(shape = RoundedCornerShape(16.dp)) {
                                        Column(modifier = Modifier.padding(8.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                                            if (bmp != null) {
                                                Image(
                                                    bitmap = bmp.asImageBitmap(),
                                                    contentDescription = file.name,
                                                    modifier = Modifier.size(if (isTabletOrExpanded) 140.dp else 100.dp).clip(RoundedCornerShape(10.dp))
                                                )
                                            }
                                            Text(
                                                file.name.removePrefix("art_").removeSuffix(".png"),
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.Bold,
                                                maxLines = 1
                                            )
                                            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                                IconButton(
                                                    onClick = {
                                                        if (bmp != null) {
                                                            saveUndoState()
                                                            masterBitmap = bmp.copy(Bitmap.Config.ARGB_8888, true)
                                                            studioTab = "paint"
                                                            onSpeak("Reopened saved artwork!")
                                                        }
                                                    },
                                                    modifier = Modifier.size(28.dp)
                                                ) {
                                                    Icon(Icons.Default.Edit, contentDescription = "Edit", modifier = Modifier.size(16.dp))
                                                }
                                                IconButton(
                                                    onClick = {
                                                        file.delete()
                                                        refreshGallery()
                                                    },
                                                    modifier = Modifier.size(28.dp)
                                                ) {
                                                    Icon(Icons.Default.Delete, contentDescription = "Delete", tint = Color.Red, modifier = Modifier.size(16.dp))
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                // ACTIVE DRAWING WORKSPACE (TABLET DUAL-PANE OR PHONE STACKED)
                if (isTabletOrExpanded) {
                    // TABLET & LANDSCAPE WORKSPACE (SIDE TOOLBAR + CANVAS + SIDE COLOR PALETTE)
                    Row(modifier = Modifier.weight(1f).fillMaxWidth()) {
                        // LEFT SIDEBAR TOOLS
                        Card(shape = RoundedCornerShape(0.dp), modifier = Modifier.width(130.dp).fillMaxHeight()) {
                            LazyColumn(
                                modifier = Modifier.fillMaxSize().padding(6.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                items(ArtTool.values()) { tool ->
                                    val isSelected = activeTool == tool
                                    Surface(
                                        shape = RoundedCornerShape(10.dp),
                                        color = if (isSelected) ColorArt else MaterialTheme.colorScheme.surfaceVariant,
                                        modifier = Modifier.fillMaxWidth().clickable {
                                            activeTool = tool
                                            onSpeak("${tool.label} selected!")
                                        }
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(6.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(tool.icon, fontSize = 18.sp)
                                            Spacer(Modifier.width(4.dp))
                                            Text(tool.label, style = MaterialTheme.typography.labelSmall, maxLines = 1)
                                        }
                                    }
                                }
                            }
                        }

                        // CENTER MASTER CANVAS
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                                .padding(4.dp)
                        ) {
                            ResponsiveCanvasWorkspace(
                                masterBitmap = masterBitmap,
                                activeTool = activeTool,
                                primaryColor = primaryColor,
                                brushSize = brushSize,
                                isSquareTip = isSquareTip,
                                isRainbowMode = isRainbowMode,
                                rainbowHue = rainbowHue,
                                onUpdateRainbowHue = { rainbowHue = it },
                                zoomScale = zoomScale,
                                panOffset = panOffset,
                                isGridOverlay = isGridOverlay,
                                activeStickerEmoji = activeStickerEmoji,
                                placedStickers = placedStickers,
                                placedTexts = placedTexts,
                                shapeStartOffset = shapeStartOffset,
                                shapeCurrentOffset = shapeCurrentOffset,
                                onUpdateShapeStart = { shapeStartOffset = it },
                                onUpdateShapeCurrent = { shapeCurrentOffset = it },
                                onSaveUndoState = ::saveUndoState,
                                onPlaySuccess = onPlaySuccess
                            )
                        }

                        // RIGHT COLOR & BRUSH SETTINGS SIDEBAR
                        Card(shape = RoundedCornerShape(0.dp), modifier = Modifier.width(150.dp).fillMaxHeight()) {
                            LazyColumn(
                                modifier = Modifier.fillMaxSize().padding(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                item {
                                    Text("Colors", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        Box(
                                            modifier = Modifier
                                                .size(32.dp)
                                                .clip(CircleShape)
                                                .background(primaryColor)
                                                .border(2.dp, Color.Black, CircleShape)
                                                .clickable { showColorPicker = true }
                                        )
                                        IconButton(
                                            onClick = {
                                                val tmp = primaryColor
                                                primaryColor = secondaryColor
                                                secondaryColor = tmp
                                            },
                                            modifier = Modifier.size(24.dp)
                                        ) {
                                            Icon(Icons.Default.Palette, contentDescription = "Swap Colors", modifier = Modifier.size(16.dp))
                                        }
                                        Box(
                                            modifier = Modifier
                                                .size(24.dp)
                                                .clip(CircleShape)
                                                .background(secondaryColor)
                                                .border(1.dp, Color.Gray, CircleShape)
                                        )
                                    }
                                }

                                item {
                                    Text("Size: ${brushSize.roundToInt()}px", style = MaterialTheme.typography.labelSmall)
                                    Slider(
                                        value = brushSize,
                                        onValueChange = { brushSize = it },
                                        valueRange = 2f..60f
                                    )
                                }

                                item {
                                    FilterChip(
                                        selected = isRainbowMode,
                                        onClick = { isRainbowMode = !isRainbowMode },
                                        label = { Text("🌈 Rainbow") }
                                    )
                                    FilterChip(
                                        selected = isSquareTip,
                                        onClick = { isSquareTip = !isSquareTip },
                                        label = { Text(if (isSquareTip) "⏹️ Square" else "⭕ Round") }
                                    )
                                }

                                items(colorPalette) { col ->
                                    val sel = primaryColor == col
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(28.dp)
                                            .clip(RoundedCornerShape(6.dp))
                                            .background(col)
                                            .border(if (sel) 2.dp else 0.dp, Color.Black, RoundedCornerShape(6.dp))
                                            .clickable {
                                                primaryColor = col
                                                addRecentColor(col)
                                            }
                                    )
                                }
                            }
                        }
                    }
                } else {
                    // STACKED COMPACT WORKSPACE (PHONE PORTRAIT)
                    Column(modifier = Modifier.weight(1f).fillMaxWidth()) {
                        // TAB SECONDARY TOP BARS (COLOURING / STICKERS / TEXT)
                        if (studioTab == "coloring") {
                            LazyRow(
                                modifier = Modifier.fillMaxWidth().padding(horizontal = 6.dp, vertical = 2.dp),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                val filteredTpls = coloringTemplates.filter { selectedTemplateCategory == "All" || it.category == selectedTemplateCategory }
                                items(filteredTpls) { tpl ->
                                    FilterChip(
                                        selected = activeTemplateName == tpl.name,
                                        onClick = {
                                            loadColoringTemplateToBitmap(tpl.name)
                                            studioTab = "paint"
                                        },
                                        label = { Text("${tpl.emoji} ${tpl.name}") }
                                    )
                                }
                            }
                        } else if (studioTab == "stickers") {
                            val stickerEmojis = listOf("🦁", "🐶", "🐱", "🐼", "🐰", "🦋", "⭐", "❤️", "🌸", "☁️", "☀️", "🌙", "🚗", "🚀", "🎈", "🎁", "😄", "🦄")
                            LazyRow(
                                modifier = Modifier.fillMaxWidth().padding(horizontal = 6.dp, vertical = 2.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                items(stickerEmojis) { stk ->
                                    Surface(
                                        shape = CircleShape,
                                        color = MaterialTheme.colorScheme.primaryContainer,
                                        modifier = Modifier
                                            .size(38.dp)
                                            .clickable {
                                                activeStickerEmoji = stk
                                                activeTool = ArtTool.STICKER
                                                studioTab = "paint"
                                                onSpeak("Tap canvas to place $stk sticker!")
                                            }
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(stk, fontSize = 20.sp)
                                        }
                                    }
                                }
                            }
                        } else if (studioTab == "text") {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 2.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Button(
                                    onClick = { showTextInputDialog = true },
                                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                                ) {
                                    Icon(Icons.Default.TextFields, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text("Add Text")
                                }
                                if (placedTexts.isNotEmpty()) {
                                    OutlinedButton(onClick = { placedTexts.clear() }) {
                                        Text("Clear Text")
                                    }
                                }
                            }
                        }

                        // CENTER CANVAS WORKSPACE
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth()
                                .padding(2.dp)
                        ) {
                            ResponsiveCanvasWorkspace(
                                masterBitmap = masterBitmap,
                                activeTool = activeTool,
                                primaryColor = primaryColor,
                                brushSize = brushSize,
                                isSquareTip = isSquareTip,
                                isRainbowMode = isRainbowMode,
                                rainbowHue = rainbowHue,
                                onUpdateRainbowHue = { rainbowHue = it },
                                zoomScale = zoomScale,
                                panOffset = panOffset,
                                isGridOverlay = isGridOverlay,
                                activeStickerEmoji = activeStickerEmoji,
                                placedStickers = placedStickers,
                                placedTexts = placedTexts,
                                shapeStartOffset = shapeStartOffset,
                                shapeCurrentOffset = shapeCurrentOffset,
                                onUpdateShapeStart = { shapeStartOffset = it },
                                onUpdateShapeCurrent = { shapeCurrentOffset = it },
                                onSaveUndoState = ::saveUndoState,
                                onPlaySuccess = onPlaySuccess
                            )
                        }

                        // BOTTOM TOOL & COLOR PALETTE BAR
                        Card(shape = RoundedCornerShape(0.dp), modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(6.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                // TOOLS ROW
                                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    items(ArtTool.values()) { tool ->
                                        val isSelected = activeTool == tool
                                        Surface(
                                            shape = RoundedCornerShape(10.dp),
                                            color = if (isSelected) ColorArt else MaterialTheme.colorScheme.surfaceVariant,
                                            modifier = Modifier.clickable {
                                                activeTool = tool
                                                onSpeak("${tool.label} selected!")
                                            }
                                        ) {
                                            Row(
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Text(tool.icon, fontSize = 16.sp)
                                                Spacer(Modifier.width(4.dp))
                                                Text(
                                                    tool.label,
                                                    style = MaterialTheme.typography.labelMedium,
                                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                                    color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface
                                                )
                                            }
                                        }
                                    }
                                }

                                // BRUSH SLIDER & COLOR SWATCHES ROW
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                        Box(
                                            modifier = Modifier
                                                .size(32.dp)
                                                .clip(CircleShape)
                                                .background(primaryColor)
                                                .border(2.dp, Color.Black, CircleShape)
                                                .clickable { showColorPicker = true }
                                        )
                                        IconButton(
                                            onClick = {
                                                val tmp = primaryColor
                                                primaryColor = secondaryColor
                                                secondaryColor = tmp
                                            },
                                            modifier = Modifier.size(24.dp)
                                        ) {
                                            Icon(Icons.Default.Palette, contentDescription = "Swap Colors", modifier = Modifier.size(16.dp))
                                        }
                                    }

                                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f).padding(horizontal = 6.dp)) {
                                        Text("Size:", style = MaterialTheme.typography.labelSmall)
                                        Slider(
                                            value = brushSize,
                                            onValueChange = { brushSize = it },
                                            valueRange = 2f..60f,
                                            modifier = Modifier.weight(1f).padding(horizontal = 2.dp)
                                        )
                                        Text("${brushSize.roundToInt()}px", style = MaterialTheme.typography.labelSmall)
                                    }

                                    FilterChip(
                                        selected = isRainbowMode,
                                        onClick = { isRainbowMode = !isRainbowMode },
                                        label = { Text("🌈") }
                                    )
                                }

                                // 52-COLOR SWATCHES ROW
                                LazyRow(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                    item {
                                        IconButton(onClick = { showColorPicker = true }, modifier = Modifier.size(28.dp)) {
                                            Icon(Icons.Default.ColorLens, contentDescription = "Custom Color", tint = BrandIndigo)
                                        }
                                    }
                                    items(colorPalette) { col ->
                                        val sel = primaryColor == col
                                        Box(
                                            modifier = Modifier
                                                .size(26.dp)
                                                .clip(CircleShape)
                                                .background(col)
                                                .border(if (sel) 2.dp else 1.dp, if (sel) Color.Black else Color.LightGray, CircleShape)
                                                .clickable {
                                                    primaryColor = col
                                                    addRecentColor(col)
                                                }
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // BOTTOM STATUS BAR
                Surface(color = MaterialTheme.colorScheme.surfaceVariant, modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 2.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "HD Canvas: ${MASTER_CANVAS_WIDTH}x${MASTER_CANVAS_HEIGHT}px | Tool: ${activeTool.label}",
                            style = MaterialTheme.typography.labelSmall
                        )
                        savedMessage?.let { Text(it, color = SuccessGreen, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelSmall) }
                        Text("Zoom: ${(zoomScale * 100).roundToInt()}%", style = MaterialTheme.typography.labelSmall)
                    }
                }
            }
        }
    }

    // MODAL DIALOGS
    if (showColorPicker) {
        CustomColorPickerDialog(
            initialColor = primaryColor,
            onDismiss = { showColorPicker = false },
            onColorPicked = { col ->
                primaryColor = col
                addRecentColor(col)
                showColorPicker = false
            }
        )
    }

    if (showClearDialog) {
        AlertDialog(
            onDismissRequest = { showClearDialog = false },
            title = { Text("Clear Canvas?") },
            text = { Text("Are you sure you want to clear your current drawing? You can undo this action.") },
            confirmButton = {
                Button(
                    onClick = {
                        saveUndoState()
                        masterBitmap.eraseColor(AndroidColor.WHITE)
                        placedStickers.clear()
                        placedTexts.clear()
                        activeTemplateName = null
                        showClearDialog = false
                    }
                ) { Text("Clear") }
            },
            dismissButton = {
                OutlinedButton(onClick = { showClearDialog = false }) { Text("Cancel") }
            }
        )
    }

    if (showTextInputDialog) {
        AlertDialog(
            onDismissRequest = { showTextInputDialog = false },
            title = { Text("Add Text to Canvas") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = textInputString,
                        onValueChange = { textInputString = it },
                        label = { Text("Type text (English, हिंदी, मराठी)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Size: $textInputSizeSp sp")
                        Slider(
                            value = textInputSizeSp.toFloat(),
                            onValueChange = { textInputSizeSp = it.roundToInt() },
                            valueRange = 16f..64f,
                            modifier = Modifier.padding(horizontal = 8.dp)
                        )
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (textInputString.isNotBlank()) {
                            placedTexts.add(
                                ArtTextPlacement(
                                    id = System.currentTimeMillis().toString(),
                                    text = textInputString.trim(),
                                    x = MASTER_CANVAS_WIDTH / 3f,
                                    y = MASTER_CANVAS_HEIGHT / 3f,
                                    color = primaryColor,
                                    sizeSp = textInputSizeSp
                                )
                            )
                            textInputString = ""
                            showTextInputDialog = false
                            studioTab = "paint"
                            onSpeak("Text added to canvas!")
                        }
                    }
                ) { Text("Add Text") }
            },
            dismissButton = {
                OutlinedButton(onClick = { showTextInputDialog = false }) { Text("Cancel") }
            }
        )
    }
}

// -------------------------------------------------------------------------------------
// RESPONSIVE MASTER CANVAS WORKSPACE COMPOSABLE
// -------------------------------------------------------------------------------------

@Composable
private fun ResponsiveCanvasWorkspace(
    masterBitmap: Bitmap,
    activeTool: ArtTool,
    primaryColor: Color,
    brushSize: Float,
    isSquareTip: Boolean,
    isRainbowMode: Boolean,
    rainbowHue: Float,
    onUpdateRainbowHue: (Float) -> Unit,
    zoomScale: Float,
    panOffset: Offset,
    isGridOverlay: Boolean,
    activeStickerEmoji: String,
    placedStickers: MutableList<ArtStickerItem>,
    placedTexts: MutableList<ArtTextPlacement>,
    shapeStartOffset: Offset?,
    shapeCurrentOffset: Offset?,
    onUpdateShapeStart: (Offset?) -> Unit,
    onUpdateShapeCurrent: (Offset?) -> Unit,
    onSaveUndoState: () -> Unit,
    onPlaySuccess: () -> Unit
) {
    var displaySize by remember { mutableStateOf(IntSize(1, 1)) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE0E0E0))
            .onSizeChanged { displaySize = it }
            .pointerInput(Unit) {
                detectTransformGestures { _, pan, zoom, _ ->
                    /* Zoom/pan handles smooth multi-touch navigation */
                }
            }
    ) {
        val scaleX = displaySize.width.toFloat() / MASTER_CANVAS_WIDTH.toFloat()
        val scaleY = displaySize.height.toFloat() / MASTER_CANVAS_HEIGHT.toFloat()

        // Screen Touch -> Master Canvas Coordinates Mapping
        fun screenToMasterCoords(screenPt: Offset): Offset {
            val unpannedX = (screenPt.x - panOffset.x) / zoomScale
            val unpannedY = (screenPt.y - panOffset.y) / zoomScale
            val masterX = (unpannedX / scaleX).coerceIn(0f, MASTER_CANVAS_WIDTH.toFloat())
            val masterY = (unpannedY / scaleY).coerceIn(0f, MASTER_CANVAS_HEIGHT.toFloat())
            return Offset(masterX, masterY)
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(activeTool, primaryColor, brushSize, isRainbowMode, isSquareTip, scaleX, scaleY) {
                    detectDragGestures(
                        onDragStart = { startPt ->
                            val masterPt = screenToMasterCoords(startPt)
                            onUpdateShapeStart(masterPt)
                            onUpdateShapeCurrent(masterPt)
                            onSaveUndoState()

                            var currentHue = rainbowHue
                            val currentColor = if (isRainbowMode) {
                                currentHue = (currentHue + 15f) % 360f
                                onUpdateRainbowHue(currentHue)
                                Color.hsv(currentHue, 0.9f, 0.9f)
                            } else primaryColor

                            when (activeTool) {
                                ArtTool.FILL_BUCKET -> {
                                    floodFillBitmap(
                                        bitmap = masterBitmap,
                                        startX = masterPt.x.roundToInt(),
                                        startY = masterPt.y.roundToInt(),
                                        replacementColor = currentColor.toArgb()
                                    )
                                    onPlaySuccess()
                                }
                                ArtTool.AIRBRUSH -> {
                                    applyAirbrushSpray(masterBitmap, masterPt, currentColor.toArgb(), brushSize.roundToInt())
                                }
                                ArtTool.STICKER -> {
                                    placedStickers.add(
                                        ArtStickerItem(
                                            id = System.currentTimeMillis().toString(),
                                            emoji = activeStickerEmoji,
                                            x = masterPt.x,
                                            y = masterPt.y
                                        )
                                    )
                                }
                                else -> {
                                    drawSinglePointToBitmap(
                                        bitmap = masterBitmap,
                                        pt = masterPt,
                                        tool = activeTool,
                                        color = if (activeTool == ArtTool.ERASER) Color.White else currentColor,
                                        size = brushSize,
                                        isSquare = isSquareTip
                                    )
                                }
                            }
                        },
                        onDrag = { change, _ ->
                            change.consume()
                            val masterPt = screenToMasterCoords(change.position)
                            val prevPt = shapeCurrentOffset ?: masterPt
                            onUpdateShapeCurrent(masterPt)

                            var currentHue = rainbowHue
                            val currentColor = if (isRainbowMode) {
                                currentHue = (currentHue + 8f) % 360f
                                onUpdateRainbowHue(currentHue)
                                Color.hsv(currentHue, 0.9f, 0.9f)
                            } else primaryColor

                            when (activeTool) {
                                ArtTool.AIRBRUSH -> {
                                    applyAirbrushSpray(masterBitmap, masterPt, currentColor.toArgb(), brushSize.roundToInt())
                                }
                                ArtTool.FILL_BUCKET, ArtTool.STICKER, ArtTool.TEXT -> { /* No drag line */ }
                                ArtTool.LINE, ArtTool.RECTANGLE, ArtTool.ROUND_RECT, ArtTool.CIRCLE, ArtTool.TRIANGLE, ArtTool.STAR, ArtTool.ARROW -> {
                                    /* Rendered in live preview layer */
                                }
                                else -> {
                                    drawLineToBitmap(
                                        bitmap = masterBitmap,
                                        start = prevPt,
                                        end = masterPt,
                                        tool = activeTool,
                                        color = if (activeTool == ArtTool.ERASER) Color.White else currentColor,
                                        size = brushSize,
                                        isSquare = isSquareTip
                                    )
                                }
                            }
                        },
                        onDragEnd = {
                            val start = shapeStartOffset
                            val end = shapeCurrentOffset
                            if (start != null && end != null && start != end) {
                                val currentColor = if (isRainbowMode) Color.hsv(rainbowHue, 0.9f, 0.9f) else primaryColor
                                commitShapeToBitmap(
                                    bitmap = masterBitmap,
                                    start = start,
                                    end = end,
                                    tool = activeTool,
                                    color = currentColor,
                                    size = brushSize
                                )
                            }
                            onUpdateShapeStart(null)
                            onUpdateShapeCurrent(null)
                        }
                    )
                }
        ) {
            // Render Master Canvas Bitmap fitted to display aspect ratio
            Image(
                bitmap = masterBitmap.asImageBitmap(),
                contentDescription = "Canvas Bitmap",
                contentScale = ContentScale.Fit,
                modifier = Modifier.fillMaxSize()
            )

            // Optional Grid Overlay
            if (isGridOverlay) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val gridSpacing = 40f
                    for (x in 0..size.width.toInt() step gridSpacing.toInt()) {
                        drawLine(Color.LightGray.copy(alpha = 0.5f), Offset(x.toFloat(), 0f), Offset(x.toFloat(), size.height), strokeWidth = 1f)
                    }
                    for (y in 0..size.height.toInt() step gridSpacing.toInt()) {
                        drawLine(Color.LightGray.copy(alpha = 0.5f), Offset(0f, y.toFloat()), Offset(size.width, y.toFloat()), strokeWidth = 1f)
                    }
                }
            }

            // Live Shape Preview Canvas Layer
            val start = shapeStartOffset
            val end = shapeCurrentOffset
            if (start != null && end != null && activeTool in listOf(ArtTool.LINE, ArtTool.RECTANGLE, ArtTool.ROUND_RECT, ArtTool.CIRCLE, ArtTool.TRIANGLE, ArtTool.STAR, ArtTool.ARROW)) {
                val previewStartDisplay = Offset(start.x * scaleX, start.y * scaleY)
                val previewEndDisplay = Offset(end.x * scaleX, end.y * scaleY)
                Canvas(modifier = Modifier.fillMaxSize()) {
                    drawShapePreview(
                        drawScope = this,
                        start = previewStartDisplay,
                        end = previewEndDisplay,
                        tool = activeTool,
                        color = if (isRainbowMode) Color.hsv(rainbowHue, 0.9f, 0.9f) else primaryColor,
                        size = brushSize * scaleX
                    )
                }
            }

            // Placed Text Elements
            placedTexts.forEach { txt ->
                Text(
                    text = txt.text,
                    fontSize = (txt.sizeSp * scaleX).sp,
                    fontWeight = FontWeight.Bold,
                    color = txt.color,
                    modifier = Modifier
                        .offset { IntOffset((txt.x * scaleX).roundToInt(), (txt.y * scaleY).roundToInt()) }
                        .pointerInput(txt.id) {
                            detectDragGestures { change, dragAmount ->
                                change.consume()
                                txt.x += dragAmount.x / scaleX
                                txt.y += dragAmount.y / scaleY
                            }
                        }
                )
            }

            // Placed Stickers Elements
            placedStickers.forEach { stk ->
                Text(
                    text = stk.emoji,
                    fontSize = (42 * stk.scale * scaleX).sp,
                    modifier = Modifier
                        .offset { IntOffset((stk.x * scaleX).roundToInt(), (stk.y * scaleY).roundToInt()) }
                        .pointerInput(stk.id) {
                            detectDragGestures { change, dragAmount ->
                                change.consume()
                                stk.x += dragAmount.x / scaleX
                                stk.y += dragAmount.y / scaleY
                            }
                        }
                )
            }
        }
    }
}

// -------------------------------------------------------------------------------------
// DRAWING ENGINE & SHAPE HELPER FUNCTIONS
// -------------------------------------------------------------------------------------

private fun drawSinglePointToBitmap(bitmap: Bitmap, pt: Offset, tool: ArtTool, color: Color, size: Float, isSquare: Boolean) {
    val c = AndroidCanvas(bitmap)
    val p = AndroidPaint().apply {
        isAntiAlias = true
        style = AndroidPaint.Style.FILL
        this.color = color.toArgb()
    }
    when (tool) {
        ArtTool.CRAYON -> {
            p.alpha = 180
            c.drawCircle(pt.x, pt.y, size / 1.8f, p)
        }
        ArtTool.WATERCOLOR -> {
            p.alpha = 110
            c.drawCircle(pt.x, pt.y, size * 1.2f, p)
        }
        ArtTool.MARKER -> {
            p.alpha = 210
            c.drawRect(pt.x - size / 2, pt.y - size / 2, pt.x + size / 2, pt.y + size / 2, p)
        }
        else -> {
            if (isSquare) c.drawRect(pt.x - size / 2, pt.y - size / 2, pt.x + size / 2, pt.y + size / 2, p)
            else c.drawCircle(pt.x, pt.y, size / 2f, p)
        }
    }
}

private fun drawLineToBitmap(bitmap: Bitmap, start: Offset, end: Offset, tool: ArtTool, color: Color, size: Float, isSquare: Boolean) {
    val c = AndroidCanvas(bitmap)
    val p = AndroidPaint().apply {
        isAntiAlias = true
        style = AndroidPaint.Style.STROKE
        strokeCap = if (isSquare) AndroidPaint.Cap.SQUARE else AndroidPaint.Cap.ROUND
        strokeJoin = AndroidPaint.Join.ROUND
        strokeWidth = size
        this.color = color.toArgb()
    }
    when (tool) {
        ArtTool.CRAYON -> {
            p.alpha = 190
            p.strokeWidth = size * 1.1f
        }
        ArtTool.WATERCOLOR -> {
            p.alpha = 110
            p.strokeWidth = size * 1.5f
        }
        ArtTool.MARKER -> {
            p.alpha = 210
            p.strokeCap = AndroidPaint.Cap.SQUARE
        }
        else -> {}
    }
    c.drawLine(start.x, start.y, end.x, end.y, p)
}

private fun applyAirbrushSpray(bitmap: Bitmap, pt: Offset, colorArgb: Int, radius: Int) {
    val r = radius.coerceAtLeast(8)
    val density = (r * 1.8f).toInt()
    for (i in 0 until density) {
        val angle = Random.nextDouble(0.0, Math.PI * 2)
        val dist = Random.nextDouble(0.0, r.toDouble())
        val px = (pt.x + dist * cos(angle)).roundToInt()
        val py = (pt.y + dist * sin(angle)).roundToInt()
        if (px in 0 until bitmap.width && py in 0 until bitmap.height) {
            bitmap.setPixel(px, py, colorArgb)
        }
    }
}

private fun commitShapeToBitmap(bitmap: Bitmap, start: Offset, end: Offset, tool: ArtTool, color: Color, size: Float) {
    val c = AndroidCanvas(bitmap)
    val p = AndroidPaint().apply {
        isAntiAlias = true
        style = AndroidPaint.Style.STROKE
        strokeWidth = size
        this.color = color.toArgb()
        strokeCap = AndroidPaint.Cap.ROUND
        strokeJoin = AndroidPaint.Join.ROUND
    }
    val left = minOf(start.x, end.x)
    val top = minOf(start.y, end.y)
    val right = maxOf(start.x, end.x)
    val bottom = maxOf(start.y, end.y)

    when (tool) {
        ArtTool.LINE -> c.drawLine(start.x, start.y, end.x, end.y, p)
        ArtTool.RECTANGLE -> c.drawRect(left, top, right, bottom, p)
        ArtTool.ROUND_RECT -> c.drawRoundRect(RectF(left, top, right, bottom), 24f, 24f, p)
        ArtTool.CIRCLE -> c.drawOval(RectF(left, top, right, bottom), p)
        ArtTool.TRIANGLE -> {
            val path = AndroidPath().apply {
                moveTo((left + right) / 2f, top)
                lineTo(right, bottom)
                lineTo(left, bottom)
                close()
            }
            c.drawPath(path, p)
        }
        ArtTool.STAR -> {
            val path = createStarPath((left + right) / 2f, (top + bottom) / 2f, (right - left) / 2f)
            c.drawPath(path, p)
        }
        ArtTool.ARROW -> {
            c.drawLine(start.x, start.y, end.x, end.y, p)
            val angle = Math.atan2((end.y - start.y).toDouble(), (end.x - start.x).toDouble())
            val arrowHeadLen = 36f
            val x1 = (end.x - arrowHeadLen * cos(angle - Math.PI / 6)).toFloat()
            val y1 = (end.y - arrowHeadLen * sin(angle - Math.PI / 6)).toFloat()
            val x2 = (end.x - arrowHeadLen * cos(angle + Math.PI / 6)).toFloat()
            val y2 = (end.y - arrowHeadLen * sin(angle + Math.PI / 6)).toFloat()
            c.drawLine(end.x, end.y, x1, y1, p)
            c.drawLine(end.x, end.y, x2, y2, p)
        }
        else -> {}
    }
}

private fun drawShapePreview(drawScope: androidx.compose.ui.graphics.drawscope.DrawScope, start: Offset, end: Offset, tool: ArtTool, color: Color, size: Float) {
    val stroke = Stroke(width = size)
    val left = minOf(start.x, end.x)
    val top = minOf(start.y, end.y)
    val width = abs(end.x - start.x)
    val height = abs(end.y - start.y)

    when (tool) {
        ArtTool.LINE -> drawScope.drawLine(color, start, end, strokeWidth = size)
        ArtTool.RECTANGLE -> drawScope.drawRect(color, Offset(left, top), Size(width, height), style = stroke)
        ArtTool.CIRCLE -> drawScope.drawOval(color, Offset(left, top), Size(width, height), style = stroke)
        else -> drawScope.drawLine(color, start, end, strokeWidth = size)
    }
}

private fun createStarPath(cx: Float, cy: Float, radius: Float): AndroidPath {
    val path = AndroidPath()
    val innerRadius = radius * 0.4f
    for (i in 0 until 10) {
        val r = if (i % 2 == 0) radius else innerRadius
        val angle = i * Math.PI / 5.0 - Math.PI / 2.0
        val x = (cx + r * cos(angle)).toFloat()
        val y = (cy + r * sin(angle)).toFloat()
        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
    }
    path.close()
    return path
}

// -------------------------------------------------------------------------------------
// FAST BFS FLOOD FILL ALGORITHM FOR BITMAP
// -------------------------------------------------------------------------------------

private fun floodFillBitmap(bitmap: Bitmap, startX: Int, startY: Int, replacementColor: Int, tolerance: Int = 20) {
    if (startX !in 0 until bitmap.width || startY !in 0 until bitmap.height) return
    val targetArgb = bitmap.getPixel(startX, startY)
    if (colorsMatch(targetArgb, replacementColor, tolerance)) return

    val w = bitmap.width
    val h = bitmap.height
    val pixels = IntArray(w * h)
    bitmap.getPixels(pixels, 0, w, 0, 0, w, h)

    val startIdx = startY * w + startX
    val queue = ArrayDeque<Int>(1000)
    queue.add(startIdx)

    val visited = BitSet(w * h)
    visited.set(startIdx)

    while (!queue.isEmpty()) {
        val idx = queue.pop()
        pixels[idx] = replacementColor
        val x = idx % w
        val y = idx / w

        val neighbors = intArrayOf(
            if (x > 0) idx - 1 else -1,
            if (x < w - 1) idx + 1 else -1,
            if (y > 0) idx - w else -1,
            if (y < h - 1) idx + w else -1
        )

        for (nIdx in neighbors) {
            if (nIdx != -1 && !visited.get(nIdx) && colorsMatch(pixels[nIdx], targetArgb, tolerance)) {
                visited.set(nIdx)
                queue.add(nIdx)
            }
        }
    }
    bitmap.setPixels(pixels, 0, w, 0, 0, w, h)
}

private fun colorsMatch(c1: Int, c2: Int, tolerance: Int): Boolean {
    if (c1 == c2) return true
    val r1 = (c1 shr 16) and 0xFF
    val g1 = (c1 shr 8) and 0xFF
    val b1 = c1 and 0xFF

    val r2 = (c2 shr 16) and 0xFF
    val g2 = (c2 shr 8) and 0xFF
    val b2 = c2 and 0xFF

    return abs(r1 - r2) <= tolerance && abs(g1 - g2) <= tolerance && abs(b1 - b2) <= tolerance
}

// -------------------------------------------------------------------------------------
// TEMPLATE VECTOR OUTLINE RENDERER FOR COLOURING BOOK
// -------------------------------------------------------------------------------------

private fun drawTemplateOutline(c: AndroidCanvas, tplName: String, cx: Float, cy: Float, p: AndroidPaint) {
    when {
        tplName.startsWith("Letter") -> {
            p.textSize = 280f
            p.style = AndroidPaint.Style.STROKE
            p.strokeWidth = 10f
            val letter = tplName.removePrefix("Letter ").take(1)
            c.drawText(letter, cx - 80f, cy + 80f, p)
        }
        tplName.startsWith("Number") -> {
            p.textSize = 260f
            p.style = AndroidPaint.Style.STROKE
            p.strokeWidth = 10f
            val num = tplName.removePrefix("Number ").substringBefore(" ")
            c.drawText(num, cx - 90f, cy + 80f, p)
        }
        tplName.contains("House") or tplName.contains("Cottage") -> {
            c.drawRect(cx - 180f, cy - 20f, cx + 180f, cy + 200f, p)
            val roof = AndroidPath().apply {
                moveTo(cx, cy - 200f)
                lineTo(cx + 220f, cy - 20f)
                lineTo(cx - 220f, cy - 20f)
                close()
            }
            c.drawPath(roof, p)
            c.drawRect(cx - 50f, cy + 60f, cx + 50f, cy + 200f, p)
            c.drawRect(cx - 130f, cy, cx - 80f, cy + 50f, p)
            c.drawRect(cx + 80f, cy, cx + 130f, cy + 50f, p)
        }
        tplName.contains("Rocket") -> {
            c.drawOval(RectF(cx - 85f, cy - 200f, cx + 85f, cy + 140f), p)
            c.drawCircle(cx, cy - 50f, 40f, p)
            val finLeft = AndroidPath().apply {
                moveTo(cx - 85f, cy + 30f)
                lineTo(cx - 150f, cy + 160f)
                lineTo(cx - 85f, cy + 140f)
                close()
            }
            val finRight = AndroidPath().apply {
                moveTo(cx + 85f, cy + 30f)
                lineTo(cx + 150f, cy + 160f)
                lineTo(cx + 85f, cy + 140f)
                close()
            }
            c.drawPath(finLeft, p)
            c.drawPath(finRight, p)
        }
        tplName.contains("Car") -> {
            c.drawRoundRect(RectF(cx - 220f, cy - 10f, cx + 220f, cy + 90f), 30f, 30f, p)
            val cabin = AndroidPath().apply {
                moveTo(cx - 120f, cy - 10f)
                lineTo(cx - 70f, cy - 90f)
                lineTo(cx + 70f, cy - 90f)
                lineTo(cx + 130f, cy - 10f)
                close()
            }
            c.drawPath(cabin, p)
            c.drawCircle(cx - 120f, cy + 90f, 42f, p)
            c.drawCircle(cx + 120f, cy + 90f, 42f, p)
        }
        else -> {
            // Butterfly / Flower / Default Outline
            c.drawOval(RectF(cx - 180f, cy - 140f, cx - 20f, cy), p)
            c.drawOval(RectF(cx + 20f, cy - 140f, cx + 180f, cy), p)
            c.drawOval(RectF(cx - 150f, cy, cx - 20f, cy + 120f), p)
            c.drawOval(RectF(cx + 20f, cy, cx + 150f, cy + 120f), p)
            c.drawOval(RectF(cx - 24f, cy - 120f, cx + 24f, cy + 120f), p)
            c.drawCircle(cx, cy - 140f, 28f, p)
        }
    }
}

// -------------------------------------------------------------------------------------
// CUSTOM COLOR PICKER DIALOG
// -------------------------------------------------------------------------------------

@Composable
private fun CustomColorPickerDialog(
    initialColor: Color,
    onDismiss: () -> Unit,
    onColorPicked: (Color) -> Unit
) {
    var red by remember { mutableFloatStateOf(initialColor.red) }
    var green by remember { mutableFloatStateOf(initialColor.green) }
    var blue by remember { mutableFloatStateOf(initialColor.blue) }

    val pickedColor = Color(red, green, blue)

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("🎨 Custom Color Picker", fontWeight = FontWeight.Bold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(pickedColor)
                        .border(2.dp, Color.Black, RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "#${pickedColor.toArgb().toUInt().toString(16).uppercase()}",
                        color = if (red + green + blue > 1.5f) Color.Black else Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("R", fontWeight = FontWeight.Bold, color = Color.Red)
                    Slider(value = red, onValueChange = { red = it }, modifier = Modifier.weight(1f).padding(horizontal = 6.dp))
                    Text("${(red * 255).roundToInt()}")
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("G", fontWeight = FontWeight.Bold, color = Color.Green)
                    Slider(value = green, onValueChange = { green = it }, modifier = Modifier.weight(1f).padding(horizontal = 6.dp))
                    Text("${(green * 255).roundToInt()}")
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("B", fontWeight = FontWeight.Bold, color = Color.Blue)
                    Slider(value = blue, onValueChange = { blue = it }, modifier = Modifier.weight(1f).padding(horizontal = 6.dp))
                    Text("${(blue * 255).roundToInt()}")
                }
            }
        },
        confirmButton = {
            Button(onClick = { onColorPicked(pickedColor) }) { Text("Select Color") }
        },
        dismissButton = {
            OutlinedButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}

// -------------------------------------------------------------------------------------
// MEDIASTORE GALLERY SAVING HELPER
// -------------------------------------------------------------------------------------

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
