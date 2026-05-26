package com.example.klinqtask.ui.product

import android.os.Bundle
import android.text.Html
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.example.klinqtask.R
import com.example.klinqtask.ui.adapter.BannerAdapter
import com.example.klinqtask.ui.adapter.ColorAdapter
import com.example.klinqtask.ui.adapter.ThumbnailAdapter
import com.example.klinqtask.utils.Resource

class ProductActivity : AppCompatActivity() {

    private val viewModel: ProductViewModel by viewModels()

    private lateinit var viewPager: ViewPager2
    private lateinit var rvColors: RecyclerView
    private lateinit var rvThumbnail: RecyclerView

    private lateinit var txtBrand: TextView
    private lateinit var txtPrice: TextView
    private lateinit var txtName: TextView
    private lateinit var txtDescription: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product)

        initViews()

        viewModel.getProductDetails()

        observeData()
    }

    private fun initViews() {

        viewPager = findViewById(R.id.viewPager)
        rvColors = findViewById(R.id.rvColors)
        rvThumbnail = findViewById(R.id.rvThumbnail)

        txtBrand = findViewById(R.id.txtBrand)
        txtPrice = findViewById(R.id.txtPrice)
        txtName = findViewById(R.id.txtName)
        txtDescription = findViewById(R.id.txtDescription)

        rvColors.layoutManager =
            LinearLayoutManager(
                this,
                LinearLayoutManager.HORIZONTAL,
                false
            )

        rvThumbnail.layoutManager =
            LinearLayoutManager(
                this,
                LinearLayoutManager.HORIZONTAL,
                false
            )
    }

    private fun observeData() {

        viewModel.productLiveData.observe(this) { response ->

            when (response) {

                is Resource.Success -> {

                    val product = response.data?.data

                    product?.let {

                        txtBrand.text = it.brand_name

                        txtPrice.text = "${it.price} KWD"

                        txtName.text = it.name

                        txtDescription.text =
                            Html.fromHtml(it.description).toString()

                        val bannerAdapter =
                            BannerAdapter(it.images)

                        viewPager.adapter = bannerAdapter

                        val thumbnailAdapter =
                            ThumbnailAdapter(it.images) { position ->

                                viewPager.currentItem = position
                            }

                        rvThumbnail.adapter = thumbnailAdapter

                        val colors =
                            it.configurable_option.firstOrNull()?.attributes

                        colors?.let { colorList ->

                            val colorAdapter =
                                ColorAdapter(colorList) { selectedColor ->

                                    val newBannerAdapter =
                                        BannerAdapter(selectedColor.images)

                                    viewPager.adapter = newBannerAdapter
                                }

                            rvColors.adapter = colorAdapter
                        }
                    }
                }

                is Resource.Error -> {

                }

                is Resource.Loading -> {

                }
            }
        }
    }
}