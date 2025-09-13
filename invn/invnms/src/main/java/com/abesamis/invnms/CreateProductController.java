package com.abesamis.invnms;
import com.abesamis.invnms.GenericProductController;
import com.abesamis.invnms.model.Product;
import com.abesamis.invnms.service.ProductService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.TextField;
import javafx.stage.Window;
import javafx.scene.image.ImageView;

public class CreateProductController extends GenericProductController {
    public ImageView imgproduct;

    @Override
    public void init() {
        clearFields("Edit");
        enableFields(true);
    }
    public void onSubmit(ActionEvent actionEvent) {
        try {
            Product product = toObject(false);
            Product newProduct = ProductService.getService().create(product);
            manageproductController.getLvproducts().getItems().add(newProduct);
            Node node = ((Node) (actionEvent.getSource()));
            Window window = node.getScene().getWindow();
            window.hide();
            stage.setTitle("Manage Product");
            stage.setScene(manageScene);
            stage.show();
        }
        catch (Exception e){
            showErrorDialog("Error encountered in creating this inventory entry", e.getMessage());
        }
    }
    public void onClose(ActionEvent actionEvent) {
        super.onClose(actionEvent);
    }
}
