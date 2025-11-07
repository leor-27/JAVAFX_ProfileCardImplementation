package com.example.profilecard;

import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.text.Text;
import javafx.scene.paint.Color;

public class HelloController {

    @FXML
    private ImageView profileImage;

    private boolean showingFirstImage = true;

    @FXML
    private Text nameText1, nameText2, quote1, quote2, followers, following;

    @FXML
    protected void onChangeImageClick() {
        if (showingFirstImage) {
            profileImage.setImage(new Image(getClass().getResource("Harley_2.png").toExternalForm()));
            setTextColors(Color.web("#d00000"), Color.web("#d00000"), Color.web("#d00000"));
        } else {
            profileImage.setImage(new Image(getClass().getResource("Harley.png").toExternalForm()));
            setTextColors(Color.BLACK, Color.BLACK, Color.web("#333333"));
        }
        showingFirstImage = !showingFirstImage;
    }

    private void setTextColors(Color nameColor, Color quoteColor, Color accountStatsColor) {
        nameText1.setFill(nameColor);
        nameText2.setFill(nameColor);
        quote1.setFill(quoteColor);
        quote2.setFill(quoteColor);
        followers.setFill(accountStatsColor);
        following.setFill(accountStatsColor);
    }
}