package com.amnex.vrvillage.activity

import android.content.Intent
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {
    override fun onResume() {
        super.onResume()

        try {
            Handler(Looper.getMainLooper()).postDelayed({
                /*try {
                    if (SharedPref(this@SplashActivity).getUser_code()!!.length>0) {*/
                        startActivity(Intent(this, DashboardActivity::class.java))
                    /*}else{
                        startActivity(Intent(this, LoginActivity::class.java))
                    }
                    finish()
                }
                catch (Ex:Exception)
                {
                    Toast.makeText(this@SplashActivity,Ex.toString(), Toast.LENGTH_LONG).show()
                }*/

            }, 3000)
        }catch (ex:Exception)
        {
            //CommonFunction(this@SplashscreenActivity).Alert_Dialog(ex.toString())
        }
    }
}