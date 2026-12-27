package com.example.prototyp

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.DialogFragment
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity(), AddObjectFragment.AddObjectListener {
    lateinit var list: ListView
    lateinit var addButton: FloatingActionButton
    lateinit var adapter: ArrayAdapter<String>
    val objects: MutableList<String> = mutableListOf(
        "Name: ASE Exam, Price: € 100.00",
        "Name: The One Ring, Price: € 50.00",
        "Name: loaded D20, Price: € 150.00"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        list = findViewById(R.id.list)
        adapter = ArrayAdapter(this, R.layout.list_items, objects)
        list.setAdapter(adapter)
        list.onItemClickListener = AdapterView.OnItemClickListener {parent, view, position, id ->
            val intent = Intent(this, ChatActivity::class.java)
            startActivity(intent)
        }

        addButton = findViewById(R.id.addButton)
        addButton.setOnClickListener(View.OnClickListener{
            AddObjectFragment().show(supportFragmentManager, "ADD_OBJECT")
        })
    }

    override fun onDialogPositiveClick(dialog: DialogFragment, name: String, price: Float) {
        objects.add("Name: $name, Price: €$price")
        adapter.notifyDataSetChanged()
    }
}