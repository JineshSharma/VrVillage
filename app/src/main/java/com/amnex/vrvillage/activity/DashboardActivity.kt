package com.amnex.vrvillage.activity

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.cardview.widget.CardView
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.amnex.vrvillage.R
import com.amnex.vrvillage.databinding.ActivityDashboardBinding
import com.google.android.material.navigation.NavigationView

class DashboardActivity : AppCompatActivity() {
    lateinit var toolbar: Toolbar
    lateinit var navView: NavigationView
    private var list: RecyclerView? = null
    private var recyclerAdapter: adapter? = null
    companion object {
        var nav_item: ArrayList<String>? = null
        var nav_icon: ArrayList<Int>? = null
        lateinit var drawer: DrawerLayout
    }
    public var binding: ActivityDashboardBinding? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDashboardBinding.inflate(getLayoutInflater());
        setContentView(binding!!.getRoot())
        setSupportActionBar(binding!!.appBarLayout.toolbar)
        list = findViewById<View>(R.id.list) as RecyclerView
        nav_item = java.util.ArrayList()
        nav_icon = java.util.ArrayList()
        drawer = binding!!.drawerLayout
        Module_Array()
        val mDrawerToggle = ActionBarDrawerToggle(this,
            binding!!.drawerLayout, binding!!.appBarLayout.toolbar, R.string.app_name, R.string.app_name)
        binding!!.drawerLayout.addDrawerListener(mDrawerToggle)
        mDrawerToggle.syncState()
        enableEdgeToEdge()

    }

    private fun Module_Array() {
        val module = arrayOf(
            getString(R.string.menu_home),
            getString(R.string.menu_logout)
        )
        val module_icon = arrayOf<Int>(
            R.drawable.icon_home,
            R.drawable.icon_logout
        )
        for (i in module.indices) {
            nav_item?.add(module[i])
            nav_icon?.add(module_icon[i])
        }

        val layoutManager = LinearLayoutManager(this)
        list!!.layoutManager = layoutManager
        recyclerAdapter = adapter(this, nav_item!!)
        list!!.adapter = recyclerAdapter

        /*val fragment: Fragment = DashboardFragment()
        val ft = supportFragmentManager.beginTransaction()
        ft.replace(R.id.frame, fragment)
        ft.commit()
        Call_Fragment(getString(R.string.app_name), this)*/
    }
    class adapter(var context: Context, var mData: List<String>) :
        RecyclerView.Adapter<adapter.myViewHolder>() {
        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): myViewHolder {
            val view = LayoutInflater.from(context)
                .inflate(R.layout.navigationrecyclerview_adapter, parent, false)
            return myViewHolder(view)
        }

        override fun onBindViewHolder(holder: myViewHolder, position: Int) {
            holder.nav.text = mData[position]
            holder.img_icon.setBackgroundResource(nav_icon!![position])
            // holder.card_icon.setCardBackgroundColor(Color.parseColor(MainActivity().getbuttonbkcolor(mData[position])))

            holder.card.setOnClickListener {
                drawer.closeDrawer(GravityCompat.START)

                val activity=context as AppCompatActivity
                //  activity.supportFragmentManager.popBackStack(null,FragmentManager.POP_BACK_STACK_INCLUSIVE)

                /*if (position==0)
                {
                    val activity=context as AppCompatActivity
                    val fragment: Fragment = DashboardFragment()
                    val ft = activity.supportFragmentManager.beginTransaction()
                    ft.replace(R.id.frame, fragment)
                    ft.commit()
                    activity.supportFragmentManager.popBackStack(null, FragmentManager.POP_BACK_STACK_INCLUSIVE)
                    //MainActivity().Call_Fragment(SharedPref(context).get_assign_scheme().toString(), context)
                }else if(position==1){
                    activity.startActivity(Intent(activity, AllComplaintsActivity::class.java))
                } else if(position==2){
                    activity.startActivity(Intent(activity, RegisteredComplaintsActivity::class.java))
                } else if(position==3){
                    activity.startActivity(Intent(activity, SubmitReportActivity::class.java))
                } else if(position==4){
                    activity.startActivity(Intent(activity, TrackingActivity::class.java))
                } else{
                    Call_Fragment(mData.get(position), context)
                }*/
            }
        }

        override fun getItemCount(): Int {
            return mData.size
        }

        inner class myViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
            var nav: TextView
            var card: CardView
            // var card_icon: CardView
            var img_icon: ImageView

            init {
                nav = itemView.findViewById<View>(R.id.nav) as TextView
                card = itemView.findViewById<View>(R.id.cardd) as CardView
                //   card_icon = itemView.findViewById(R.id.card_btn)
                img_icon = itemView.findViewById(R.id.img_icon)

            }
        }
    }
}