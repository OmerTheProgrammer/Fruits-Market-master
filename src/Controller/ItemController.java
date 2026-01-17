package Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import mains.Main;
import mains.MyListener;
import model.Product;

import java.util.Objects;

public class ItemController {
    @FXML
    private Label nameLabel;

    @FXML
    private Label priceLable;

    @FXML
    private ImageView img;

    @FXML
    private void click(MouseEvent mouseEvent) {
        myListener.onClickListener(product);
    }

    private Product product;
    private MyListener myListener;

    public void setData(Product product, MyListener myListener) {
        this.product = product;
        this.myListener = myListener;
        nameLabel.setText(product.get_name());
        priceLable.setText(Main.CURRENCY + product.get_price());
        Image image = new Image(Objects.requireNonNull(getClass().getResourceAsStream(product.get_imgSrc())));
        img.setImage(image);
    }
}
