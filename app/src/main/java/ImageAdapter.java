package com.example.lab9a_nratiqahzz1;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;

public class ImageAdapter extends BaseAdapter {

    private Context context;
    private ArrayList<Uri> imageList;

    public ImageAdapter(Context context,
                        ArrayList<Uri> imageList) {

        this.context = context;
        this.imageList = imageList;
    }

    @Override
    public int getCount() {
        return imageList.size();
    }

    @Override
    public Object getItem(int position) {
        return imageList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(
            int position,
            View convertView,
            ViewGroup parent) {

        ImageView imageView;

        if (convertView == null) {

            imageView = new ImageView(context);

            imageView.setLayoutParams(
                    new ViewGroup.LayoutParams(
                            300,
                            300));

            imageView.setScaleType(
                    ImageView.ScaleType.CENTER_CROP);

        } else {

            imageView = (ImageView) convertView;
        }

        Glide.with(context)
                .load(imageList.get(position))
                .into(imageView);

        return imageView;
    }
}