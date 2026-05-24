package com.example.gokulahealth

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.github.mikephil.charting.charts.LineChart
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet

class YieldGraphActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_yield_graph)

        val lineChart =
            findViewById<LineChart>(R.id.lineChart)

        val entries = ArrayList<Entry>()

        entries.add(Entry(1f, 5f))
        entries.add(Entry(2f, 6f))
        entries.add(Entry(3f, 4f))
        entries.add(Entry(4f, 7f))
        entries.add(Entry(5f, 5f))

        val dataSet =
            LineDataSet(entries, "Milk Yield")

        val lineData =
            LineData(dataSet)

        lineChart.data = lineData

        lineChart.invalidate()
    }
}