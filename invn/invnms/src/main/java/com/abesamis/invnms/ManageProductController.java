package com.abesamis.invnms;
import com.abesamis.invnms.model.Product;
import com.abesamis.invnms.service.ProductService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.image.ImageView;
import javafx.scene.Scene;
import javafx.scene.Node;
import javafx.stage.Window;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import lombok.Getter;
import lombok.Setter;

public class ManageProductController extends GenericProductController {
	@Setter
	Stage stage;

	@Setter
	Scene createViewScene;

	@Setter
	Scene editViewScene;

	@Setter
	Scene deleteViewScene;

	public ImageView productImage;
	@FXML
	public Button btnCreate;

	@FXML
	public Button btnEdit;

	@FXML
	public Button btnDelete;

	@FXML
	public Button btnClose;

	@FXML
	public Button imageButton;
	Product selectedItem;

	@FXML
	@Getter
	private ListView<Product> lvproducts;

	@Override
	public void init() {
		try {
			Product[] products = ProductService.getService().getAll();
			lvproducts.getItems().addAll(products);
			enableFields(false);
		}
		catch (Exception e){
			showErrorDialog("Message: ", e.getMessage());
		}
	}

	public void onAction(MouseEvent mouseEvent) {
		GenericProductController.selectedItem = lvproducts.getSelectionModel().getSelectedItem();
		if(GenericProductController.selectedItem == null) {
			return;
		}
		setFields("Manage");
	}
	public void onCreate(ActionEvent actionEvent)  throws Exception {
		Node node = ((Node) (actionEvent.getSource()));
		Scene currentScene = node.getScene();
		Window window = currentScene.getWindow();
		window.hide();
		if(createViewScene == null){
			FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("create-invn-view.fxml"));
			Parent root = fxmlLoader.load();
			CreateProductController controller = fxmlLoader.getController();
			controller.setStage(stage);
			createViewScene = new Scene(root, 300, 720);
			controller.setManageScene(manageScene);
			controller.setSplashScene(splashScene);
			controller.setManageproductController(this);
		}

		stage.setTitle("Create Product");
		stage.setScene(createViewScene);
		stage.show();
	}
	public void onEdit(ActionEvent actionEvent)  throws Exception {
		if(GenericProductController.selectedItem == null){
			showErrorDialog("Please select a product from the list", "Cannot edit");
		return;
		}
		Node node = ((Node) (actionEvent.getSource()));
		Scene currentScene = node.getScene();
		Window window = currentScene.getWindow();
		window.hide();
		if (editViewScene == null) {
			FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("edit-invn-view.fxml"));
			Parent root = fxmlLoader.load();
			EditProductController controller = fxmlLoader.getController();

			controller.setStage(stage);
			controller.setManageScene(manageScene);
			controller.setSplashScene(splashScene);
			controller.setManageproductController(this);

			controller.init(); // ✅ Call after FXML fields injected

			editViewScene = new Scene(root, 300, 720);
		}
		stage.setTitle("Edit Product");
		stage.setScene(editViewScene);
		stage.show();
	}
	public void onDelete(ActionEvent actionEvent)  throws Exception {
		if(GenericProductController.selectedItem == null){
			showErrorDialog("Please select a product from the list", "Cannot delete");
		return;
		}
		Node node = ((Node) (actionEvent.getSource()));
		Scene currentScene = node.getScene();
		Window window = currentScene.getWindow();
		window.hide();
		if(deleteViewScene == null){
			FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("delete-invn-view.fxml"));
			Parent root = fxmlLoader.load();
			DeleteProductController controller = fxmlLoader.getController();
			controller.setStage(stage);
			deleteViewScene = new Scene(root, 300, 720);
			controller.setManageScene(manageScene);
			controller.setSplashScene(splashScene);
			controller.setManageproductController(this);
		}
		stage.setTitle("Delete Product");
		stage.setScene(deleteViewScene);
		stage.show();
	}
	public void onClose(ActionEvent actionEvent) {
		super.onClose(actionEvent);
	}

}
