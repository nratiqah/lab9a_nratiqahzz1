package com.example.lab9a_nratiqahzz1;

import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.GridView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class GalleryActivity extends AppCompatActivity {

    private GridView gridView;
    private ArrayList<Uri> imageList;
    private ImageAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gallery);

        gridView = findViewById(R.id.gridView);

        imageList = new ArrayList<>();

        loadImages();

        adapter = new ImageAdapter(
                this,
                imageList);

        gridView.setAdapter(adapter);

        gridView.setOnItemClickListener(
                (parent, view, position, id) -> {

                    Intent intent =
                            new Intent(
                                    GalleryActivity.this,
                                    ImageViewActivity.class);

                    intent.putExtra(
                            "imageUri",
                            imageList.get(position).toString());

                    startActivity(intent);
                });
    }

    @Override
    protected void onResume() {

        super.onResume();

        imageList.clear();

        loadImages();

        adapter.notifyDataSetChanged();
    }

    private void loadImages() {

        String[] projection = {
                MediaStore.Images.Media._ID
        };

        Cursor cursor =
                getContentResolver().query(
                        MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
                        projection,
                        null,
                        null,
                        MediaStore.Images.Media.DATE_ADDED + " DESC");

        if (cursor != null) {

            int columnIndex =
                    cursor.getColumnIndexOrThrow(
                            MediaStore.Images.Media._ID);

            while (cursor.moveToNext()) {

                long id =
                        cursor.getLong(columnIndex);

                Uri uri =
                        Uri.withAppendedPath(
                                MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
                                String.valueOf(id));

                imageList.add(uri);
            }

            cursor.close();
        }
    }
}