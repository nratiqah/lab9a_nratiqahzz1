package com.example.lab9a_nratiqahzz1;

import android.Manifest;
import android.content.ContentValues;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.bumptech.glide.Glide;

public class MainActivity extends AppCompatActivity {

    private Button btnCapture, btnGallery;
    private ImageView imageView;

    private Uri imageUri;

    private static final int CAMERA_PERMISSION_CODE = 100;

    private final ActivityResultLauncher<Uri> cameraLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.TakePicture(),
                    result -> {

                        if (result) {

                            Glide.with(this)
                                    .load(imageUri)
                                    .into(imageView);

                            Toast.makeText(
                                            this,
                                            "Image Saved",
                                            Toast.LENGTH_SHORT)
                                    .show();
                        }
                    });

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnCapture = findViewById(R.id.btnCapture);
        btnGallery = findViewById(R.id.btnGallery);
        imageView = findViewById(R.id.imageView);

        btnCapture.setOnClickListener(v -> {

            if (ActivityCompat.checkSelfPermission(
                    this,
                    Manifest.permission.CAMERA)
                    != PackageManager.PERMISSION_GRANTED) {

                ActivityCompat.requestPermissions(
                        this,
                        new String[]{
                                Manifest.permission.CAMERA
                        },
                        CAMERA_PERMISSION_CODE);

            } else {

                openCamera();
            }
        });

        btnGallery.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            MainActivity.this,
                            GalleryActivity.class);

            startActivity(intent);
        });
    }

    private void openCamera() {

        ContentValues values =
                new ContentValues();

        values.put(
                MediaStore.Images.Media.TITLE,
                "Lab9_Image");

        values.put(
                MediaStore.Images.Media.DESCRIPTION,
                "Captured Image");

        imageUri =
                getContentResolver().insert(
                        MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
                        values);

        cameraLauncher.launch(imageUri);
    }

    @Override
    public void onRequestPermissionsResult(
            int requestCode,
            @NonNull String[] permissions,
            @NonNull int[] grantResults) {

        super.onRequestPermissionsResult(
                requestCode,
                permissions,
                grantResults);

        if (requestCode ==
                CAMERA_PERMISSION_CODE
                &&
                grantResults.length > 0
                &&
                grantResults[0]
                        == PackageManager.PERMISSION_GRANTED) {

            openCamera();

        } else {

            Toast.makeText(
                            this,
                            "Camera Permission Denied",
                            Toast.LENGTH_SHORT)
                    .show();
        }
    }
}