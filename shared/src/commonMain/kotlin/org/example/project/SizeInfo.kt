package org.example.project

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.geometry.Offset

class SizeInfo(
    xMin: Double,
    xMax: Double,
    yMin: Double,
    yMax: Double,
    width: Float = 0f,
    height: Float = 0f
) {
    var xMin by mutableStateOf(xMin)
    var xMax by mutableStateOf(xMax)
    var yMin by mutableStateOf(yMin)
    var yMax by mutableStateOf(yMax)
    var width by mutableStateOf(width)
    var height by mutableStateOf(height)

    fun toCartesianPoint(sp: ScreenPoint): CartesianPoint {
        val x = xMin + (sp.x / width) * (xMax - xMin)
        val y = yMax - (sp.y / height) * (yMax - yMin)
        return CartesianPoint(x, y)
    }

    fun toScreenPoint(cp: CartesianPoint): ScreenPoint {
        val spX = ((cp.x - xMin) / (xMax - xMin) * width).toFloat()
        val spY = ((yMax - cp.y) / (yMax - yMin) * height).toFloat()
        return ScreenPoint(spX, spY)
    }

    fun changeX() {
        if (height <= 0f) return
        val center = (xMin + xMax) / 2.0
        val newHalfWidth = (yMax - yMin) * (width / height) / 2.0
        xMin = center - newHalfWidth
        xMax = center + newHalfWidth
    }

    fun changeY() {
        if (width <= 0f) return
        val center = (yMin + yMax) / 2.0
        val newHalfHeight = (xMax - xMin) * (height / width) / 2.0
        yMin = center - newHalfHeight
        yMax = center + newHalfHeight
    }

    fun zoomIn(center: Offset, factor: Double = 0.8) {
        if (width <= 0f || height <= 0f) return
        val p = ScreenPoint(center).toCartesianPoint(this)
        xMin = p.x - (p.x - xMin) * factor
        xMax = p.x + (xMax - p.x) * factor
        yMin = p.y - (p.y - yMin) * factor
        yMax = p.y + (yMax - p.y) * factor
    }

    fun zoomOut(center: Offset, factor: Double = 1.25) {
        if (width <= 0f || height <= 0f) return
        val p = ScreenPoint(center).toCartesianPoint(this)
        xMin = p.x - (p.x - xMin) * factor
        xMax = p.x + (xMax - p.x) * factor
        yMin = p.y - (p.y - yMin) * factor
        yMax = p.y + (yMax - p.y) * factor
    }
}