package com.example.mybusyfish

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.mybusyfish.databinding.LocationBanner2LayoutBinding

class LocationBanner2Fragment: Fragment() {
    private lateinit var binding: LocationBanner2LayoutBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = LocationBanner2LayoutBinding.inflate(inflater, container, false)
        return binding.root
    }
}