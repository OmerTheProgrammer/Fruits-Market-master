package Controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import mains.Main;
import mains.MyListener;
import model.Product;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class MarketController implements Initializable {
    @FXML
    private VBox chosenProductCard;

    @FXML
    private Label productNameLable;

    @FXML
    private Label productPriceLabel;

    @FXML
    private ImageView productImg;

    @FXML
    private ScrollPane scroll;

    @FXML
    private GridPane grid;

    private List<Product> products = new ArrayList<>();
    private Image image;
    private MyListener myListener;

    private List<Product> getData() {
        List<Product> products = new ArrayList<>();
        Product product;

        product = new Product();
        product.set_name("sport shirt");
        product.set_price(99.2);
        product.set_imgSrc("/img/sport shirt.png");
        product.set_color("6A7324");
        products.add(product);

        product = new Product();
        product.set_name("shorts");
        product.set_price(100.8);
        product.set_imgSrc("/img/short jeans.png");
        product.set_color("A7745B");
        products.add(product);

        product = new Product();
        product.set_name("shirt");
        product.set_price(130.31);
        product.set_imgSrc("/img/short.png");
        product.set_color("F16C31");
        products.add(product);

        product = new Product();
        product.set_name("basic");
        product.set_price(69.69);
        product.set_imgSrc("/img/basic.png");
        product.set_color("22371D");
        products.add(product);

        product = new Product();
        product.set_name("dress");
        product.set_price(100.5);
        product.set_imgSrc("/img/dress.png");
        product.set_color("FB5D03");
        products.add(product);

        product = new Product();
        product.set_name("outfit 1");
        product.set_price(88.5);
        product.set_imgSrc("/img/outfit 1.png");
        product.set_color("80080C");
        products.add(product);

        product = new Product();
        product.set_name("grid");
        product.set_price(21);
        product.set_imgSrc("/img/grid.png");
        product.set_color("FFB605");
        products.add(product);

        product = new Product();
        product.set_name("outfit 2");
        product.set_price(69.3);
        product.set_imgSrc("/img/outfit 2.png");
        product.set_color("5F060E");
        products.add(product);

        product = new Product();
        product.set_name("lime shirt");
        product.set_price(120.7);
        product.set_imgSrc("/img/lime shirt.png");
        product.set_color("E7C00F");
        products.add(product);

        product = new Product();
        product.set_name("jeans");
        product.set_price(200);
        product.set_imgSrc("/img/jeans.png");
        product.set_color("714141");
        products.add(product);

        return products;
    }

    private void setChosenProduct(Product product) {
        productNameLable.setText(product.get_name());
        productPriceLabel.setText(Main.CURRENCY + product.get_price());
        image = new Image(getClass().getResourceAsStream(product.get_imgSrc()));
        productImg.setImage(image);
        chosenProductCard.setStyle("-fx-background-color: #" + product.get_color() + ";\n" +
                "    -fx-background-radius: 30;");
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        products.addAll(getData());
        if (!products.isEmpty()) {
            setChosenProduct(products.get(0));
            myListener = this::setChosenProduct;
        }
        int column = 0;
        int row = 1;
        try {
            for (int i = 0; i < products.size(); i++) {
                FXMLLoader fxmlLoader = new FXMLLoader();
                fxmlLoader.setLocation(getClass().getResource("/views/item.fxml"));
                AnchorPane anchorPane = fxmlLoader.load();

                ItemController itemController = fxmlLoader.getController();
                itemController.setData(products.get(i), myListener);

                if (column == 3) {
                    column = 0;
                    row++;
                }

                grid.add(anchorPane, column++, row); //(child,column,row)
                //set grid width
                grid.setMinWidth(Region.USE_COMPUTED_SIZE);
                grid.setPrefWidth(Region.USE_COMPUTED_SIZE);
                grid.setMaxWidth(Region.USE_PREF_SIZE);

                //set grid height
                grid.setMinHeight(Region.USE_COMPUTED_SIZE);
                grid.setPrefHeight(Region.USE_COMPUTED_SIZE);
                grid.setMaxHeight(Region.USE_PREF_SIZE);

                GridPane.setMargin(anchorPane, new Insets(10));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
