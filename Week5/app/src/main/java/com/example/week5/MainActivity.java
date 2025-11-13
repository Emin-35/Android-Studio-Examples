package com.example.week5;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    //GUI controls
    private TextView txtMsg, caption;
    private ViewGroup scrollViewgroup;
    //each frame in the HorizontalScrollView has [icon, caption]
    //large image frame for displaying high-quality selected image(imageSelected)
    private ImageView icon, imageSelected;
    //frame-captions

    /*
    String[] items = { "Data-1", "Data-2", "Data-3", "Data-4", "Data-5",
            "Data-3", "Data-7", "Data-8", "Data-9", "Data-10", "Data-11",
            "Data-12", "Data-13", "Data-14", "Data-15", "Data-16",
            "Data-17", "Data-18", "Data-19", "Data-20"};

    //frame-icons ( 100X100 thumbnails )
    Integer[] icons = { R.drawable.icon1, R.drawable.icon2,
            R.drawable.icon3, R.drawable.icon4,
            R.drawable.icon5, R.drawable.icon6,
            R.drawable.icon7, R.drawable.icon8,
            R.drawable.icon9, R.drawable.icon10,
            R.drawable.icon11, R.drawable.icon12,
            R.drawable.icon13, R.drawable.icon14,
            R.drawable.icon15, R.drawable.icon16,
            R.drawable.icon17, R.drawable.icon18,
            R.drawable.icon19, R.drawable.icon20};
    //large images to be shown (individually) in an ImageView
    Integer[] images = { R.drawable.images1,
            R.drawable.images2, R.drawable.images3,
            R.drawable.images4, R.drawable.images5,
            R.drawable.images6, R.drawable.images7,
            R.drawable.images8, R.drawable.images9,
            R.drawable.images10, R.drawable.images11,
            R.drawable.images12, R.drawable.images13,
            R.drawable.images14, R.drawable.images15,
            R.drawable.images16, R.drawable.images17,
            R.drawable.images18, R.drawable.images19,
            R.drawable.images20};
     */

    //Instead of writing by hand we can use these 3 functions.
    private String[] generateStringArrayItems(int count) {
        String[] items = new String[count];
        for (int i = 1; i <= count; i++) {
            items[i - 1] = "Data-" + i;
        }
        return items;
    }
    private Integer[] generateIconArray(int count) {
        Integer[] icons = new Integer[count];
        for (int i = 1; i <= count; i++) {
            int resourceId = getResources().getIdentifier("icon" + i, "drawable", getPackageName());
            icons[i - 1] = resourceId;
        }
        return icons;
    }

    private Integer[] generateImagesArray(int count) {
        Integer[] images = new Integer[count];
        for (int i = 1; i <= count; i++) {
            int resourceId = getResources().getIdentifier("images" + i, "drawable", getPackageName());
            images[i - 1] = resourceId;
        }
        return images;
    }

    Integer[] icons,images;
    String[] items;
    int numberOfItems = 20; //Adjust the number of items you need

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        //bind GUI controls to Java classes
        txtMsg = (TextView) findViewById(R.id.txtMsg);
        imageSelected = (ImageView) findViewById(R.id.imageSelected);
        //this layout goes inside the HorizontalScrollView
        scrollViewgroup = (ViewGroup) findViewById(R.id.viewGroup);

        items = generateStringArrayItems(numberOfItems);
        icons = generateIconArray(numberOfItems);
        images = generateImagesArray(numberOfItems);

        //populate the ScrollView
        for (int i = 0; i < items.length; i++) {
            //create single frames [icon & caption] using XML inflater (We use the custom xml file we created)
            final View singleFrame = getLayoutInflater().inflate(R.layout.frame_icons_caption, null);
            //frame-0, frame-1, frame-2, ... and so on
            singleFrame.setId(i);
            TextView caption = (TextView) singleFrame.findViewById(R.id.caption);
            ImageView icon = (ImageView) singleFrame.findViewById(R.id.icon);
            //put data [icon, caption] in each frame
            icon.setImageResource(icons[i]);
            caption.setText(items[i]);
            //add frame to the scrollView
            scrollViewgroup.addView(singleFrame);

            //each single frame gets its own click listener
            singleFrame.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int temp = 1;
                    temp += singleFrame.getId();
                    String text = "Selected position: " + temp;
                    txtMsg.setText(text);
                    showLargeImage(singleFrame.getId());
                }
            });// listener
        }// for – populating ScrollView
    }

    //display a high-quality version of the image selected using thumbnails

    protected void showLargeImage(int frameId) {
        Drawable selectedLargeImage = getResources().getDrawable(images[frameId]);
        imageSelected.setBackground(selectedLargeImage);
    }
}