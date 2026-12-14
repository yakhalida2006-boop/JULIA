package org.example.project

class CartesianPoint {
    val x: Double
    val y: Double

    constructor(sp: ScreenPoint, sizeInfo: SizeInfo) {
        val converted = sizeInfo.toCartesianPoint(sp)
        x = converted.x
        y = converted.y
    }

    constructor(x: Double, y: Double) {
        this.x = x
        this.y = y
    }

    fun toScreenPoint(sizeInfo: SizeInfo): ScreenPoint {
        return sizeInfo.toScreenPoint(this)
    }
}