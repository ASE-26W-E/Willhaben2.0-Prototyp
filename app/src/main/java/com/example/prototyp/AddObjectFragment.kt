package com.example.prototyp

import android.app.AlertDialog
import android.app.Dialog
import android.content.Context
import android.content.DialogInterface
import android.os.Bundle
import android.widget.EditText
import androidx.fragment.app.DialogFragment

class AddObjectFragment : DialogFragment() {
    internal lateinit var listener: AddObjectListener

    interface AddObjectListener{
        fun onDialogPositiveClick(dialog: DialogFragment, name: String, price: Float)
    }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        try {
            listener = context as AddObjectListener
        } catch (e: ClassCastException) {
            throw ClassCastException((context.toString() +
                    " must implement AddObjectListener"))
        }
    }

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        return activity?.let {
            val builder = AlertDialog.Builder(it)
            val inflater = requireActivity().layoutInflater
            val dialogView = inflater.inflate(R.layout.add_object_screen, null)

            val nameInput = dialogView.findViewById<EditText>(R.id.input_objectName)
            val priceInput = dialogView.findViewById<EditText>(R.id.input_objectPrice)

            builder.setView(dialogView)
                .setMessage("Add Object to sell")
                .setPositiveButton("Done", DialogInterface.OnClickListener{dialog, id ->
                    val name = nameInput.text.toString()
                    val price = priceInput.text.toString().toFloatOrNull() ?: 0f
                    listener.onDialogPositiveClick(this, name, price)
                })
                .setNegativeButton("Cancel", DialogInterface.OnClickListener{dialog, id ->
                    dialog.cancel()
                })
            builder.create()
        } ?: throw IllegalStateException("Activity cannot be null")
    }
}