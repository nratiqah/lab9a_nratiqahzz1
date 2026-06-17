package com.example.lab9a_nratiqahzz1;

import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;

public class ImageViewActivity
        extends AppCompatActivity {

    private ImageView fullImageView;

    private TextView imageTimestamp;

    private Button deleteButton;

    private Uri imageUri;

    @Override
    protected void onCreate(
            Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(
                R.layout.activity_image_view);

        fullImageView =
                findViewById(
                        R.id.fullImageView);

        imageTimestamp =
                findViewById(
                        R.id.imageTimestamp);

        deleteButton =
                findViewById(
                        R.id.deleteButton);

        String uriString =
                getIntent()
                        .getStringExtra(
                                "imageUri");

        if (uriString != null) {

            imageUri =
                    Uri.parse(uriString);

            Glide.with(this)
                    .load(imageUri)
                    .into(fullImageView);
        }

        imageTimestamp.setText(
                "Taken on : Available");

        deleteButton.setOnClickListener(v -> {

            try {

                getContentResolver()
                        .delete(
                                imageUri,
                                null,
                                null);

                Toast.makeText(
                                this,
                                "Image Deleted",
                                Toast.LENGTH_SHORT)
                        .show();

                finish();

            } catch (Exception e) {

                Toast.makeText(
                                this,
                                "Delete Failed",
                                Toast.LENGTH_SHORT)
                        .show();
            }
        });
    }
}