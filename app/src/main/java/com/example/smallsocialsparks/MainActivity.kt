package com.example.smallsocialsparks

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    lateinit var btnSubmit: Button
    lateinit var btnClear: Button
    lateinit var txtTimeofDay: EditText
    lateinit var txtResult: TextView

    //These are the keywords for each time of day that the user enters.

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        btnSubmit = findViewById(R.id.btnSubmit)
        btnClear = findViewById(R.id.btnClear)
        txtTimeofDay = findViewById(R.id.txtTimeofDay)
        txtResult = findViewById(R.id.txtResult)

        btnSubmit.setOnClickListener{

            // The display for the topic for each time of day  when the if statements are used.

            // This is from the text color change that is from the color.xml file answer on the Stack Overflow:
            // https://stackoverflow.com/questions/

            val timeofday = txtTimeofDay.text.toString()
                .trim()
                .lowercase()
            txtResult.setTextColor(getColor(R.color.black))
            Log.d("SocialSpark", "User Input: $timeofday")
            if (timeofday.isEmpty()) {//Handle empty case
            } else if (timeofday=="morning") {
                Log.d("APP_DEBUG","Morning executed")
                txtResult.setTextColor(getColor(R.color.black))
                txtResult.setText("Send a 'Good Morning' message to all your friends and family.")
            } else if (timeofday.contains("mid-morning")) {
                Log.d("APP_DEBUG", "Mid-Morning executed")
                txtResult.setTextColor(getColor(R.color.black))
                txtResult.setText("Share something interesting with your friends and family.")
            } else if (timeofday=="afternoon") {
                Log.d("APP_DEBUG", "Afternoon executed")
                txtResult.setText("Send a fast 'Thinking of you' message.")
                txtResult.setTextColor(getColor(R.color.black))
            } else if (timeofday.contains("afternoon snack")) {
                Log.d("APP_DEBUG", "Afternoon-snack executed")
                txtResult.setTextColor(getColor(R.color.black))
                txtResult.setText("Call someone for a 5-min catch up conversation.")
            } else if (timeofday=="dinner") {
                Log.d("APP_DEBUG", "dinner executed")
                txtResult.setTextColor(getColor(R.color.black))
                txtResult.setText("Leave a very thoughtful message on a frineds or family's post.")
            } else if (timeofday.contains("after dinner")) {
                Log.d("APP_DEBUG", "After Dinner executed")
                txtResult.setTextColor(getColor(R.color.black))
                txtResult.setText("Leave a thoughtful message to a family member.")
            } else if (timeofday.contains("night time")) {
                Log.d("APP_DEBUG", "Night Time executed")
                txtResult.setTextColor(getColor(R.color.black))
                txtResult.setText("Leave a thoughtful message to a family member that means a lot to you.")
            } else if (timeofday=="night") {
                Log.d("APP_DEBUG", "Night executed")
                txtResult.setTextColor(getColor(R.color.black))
                txtResult.setText("If time of day does not recognized. Should try 'Morning' or 'Dinner'")
            } else {
                txtResult.setTextColor(getColor(R.color.red))
                txtResult.text = "$timeofday!!! PLease enter valid time of day from key words above!!!!"
                Log.d("SocialSpark", "Displaying suggestions: ${txtResult.text}")
            }


            //Acts as a "Safety net" - if it prevents the app from doing nothing.
        }

        btnClear.setOnClickListener {
            txtTimeofDay.text.clear()
            txtResult.text = ""
            Log.d("SocialSpark", "Ui has been reset")
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}