// OnPostActionListener.kt
package com.arico.pert5post

interface OnPostActionListener {
    fun onEdit(position: Int, post: Post)
    fun onDelete(position: Int)
}
