package org.example.project

import androidx.compose.ui.geometry.Offset

class ScreenPoint(val x: Float, val y: Float) {
    constructor(offset: Offset) : this(offset.x, offset.y)

    constructor(cp: CartesianPoint, sizeInfo: SizeInfo) : this(
        sizeInfo.toScreenPoint(cp).x,
        sizeInfo.toScreenPoint(cp).y
    )

    fun toCartesianPoint(sizeInfo: SizeInfo): CartesianPoint {
        return sizeInfo.toCartesianPoint(this)
    }

    fun toOffset(): Offset {
        return Offset(x, y)
    }
}