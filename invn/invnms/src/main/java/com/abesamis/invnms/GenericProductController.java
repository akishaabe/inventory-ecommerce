package com.abesamis.invnms;
import com.abesamis.invnms.model.*;
import com.abesamis.invnms.service.CategoryService;
import com.abesamis.invnms.service.WarehouseService;
import com.abesamis.invnms.service.StockLevelService;
import com.abesamis.invnms.service.TypeService;
import com.abesamis.invnms.service.StatusService;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Date;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.stage.Window;
import lombok.Setter;
import javafx.util.StringConverter;
import java.net.URL;
import javafx.scene.Node;
import javafx.event.ActionEvent;

import java.text.SimpleDateFormat;
import java.util.ResourceBundle;
import java.util.Locale;

public class GenericProductController implements Initializable{
	@Setter
	CreateProductController createproductController;

	@Setter
	DeleteProductController deleteproductController ;

	@Setter
	EditProductController editproductController;

	@Setter
	ManageProductController manageproductController;

	@Setter
	Stage stage;

	@Setter
	Scene splashScene;

	@Setter
	Scene manageScene;

	@Setter
	public ListView<Product> lvProducts;

	@Setter
	public static Product selectedItem;
	public TextField txtId;
	public TextField txtProductname;
	//public TextField txtLastname;
	//public TextField txtEmail;
	//public TextField txtPhoneNumber;
	//public DatePicker dtHireDate;
	public ComboBox<Category> cmbCategory;
	public TextField txtCategoryName;
	public ComboBox<Warehouse> cmbWarehouse;
	public TextField txtWarehouseName;
	public ComboBox<StockLevel> cmbStockLevel;
	public TextField txtStockLevelName;
	public ComboBox<Type> cmbType;
	public TextField txtTypeName;
	public ComboBox<Status> cmbStatus;
	public TextField txtStatusName;
	//public TextField txtAddress;
	//public TextField txtCountry;
	//public TextField txtState;
	//public TextField txtCity;
	//public DatePicker dtDateOfBirth;
	@FXML
	protected TextField txtPrice;


	@Override
	public void initialize(URL url, ResourceBundle resourceBundle) {
		Category[] categories =  (Category[]) CategoryService.getService().getAll();
		cmbCategory.getItems().addAll(categories);
		StringConverter<Category> categoryConverter = new StringConverter<Category>() {
			@Override
			public String toString(Category category) {
			if(category==null)
				return "";
			else
				return category.toString();
			}
			@Override
			public Category fromString(String s) {
				if(!s.isEmpty()){
					for (Category category : categories) {
						if (s.equals(category.getName())){
							return category;
						}
					}
				}
				return null;
			}
		};
		cmbCategory.setConverter(categoryConverter);
		Warehouse[] warehouses =  (Warehouse[]) WarehouseService.getService().getAll();
		cmbWarehouse.getItems().addAll(warehouses);
		StringConverter<Warehouse> warehouseConverter = new StringConverter<Warehouse>() {
			@Override
			public String toString(Warehouse warehouse) {
			if(warehouse==null)
				return "";
			else
				return warehouse.toString();
			}
			@Override
			public Warehouse fromString(String s) {
				if(!s.isEmpty()){
					for (Warehouse warehouse : warehouses) {
						if (s.equals(warehouse.getName())){
							return warehouse;
						}
					}
				}
				return null;
			}
		};
		cmbWarehouse.setConverter(warehouseConverter);
		StockLevel[] stockLevels =  (StockLevel[]) StockLevelService.getService().getAll();
		cmbStockLevel.getItems().addAll(stockLevels);
		StringConverter<StockLevel> stocklevelConverter = new StringConverter<StockLevel>() {
			@Override
			public String toString(StockLevel stocklevel) {
			if(stocklevel==null)
				return "";
			else
				return stocklevel.toString();
			}
			@Override
			public StockLevel fromString(String s) {
				if(!s.isEmpty()){
					for (StockLevel stocklevel : stockLevels) {
						if (s.equals(stocklevel.getName())){
							return stocklevel;
						}
					}
				}
				return null;
			}
		};
		cmbStockLevel.setConverter(stocklevelConverter);
		Type[] types =  (Type[]) TypeService.getService().getAll();
		cmbType.getItems().addAll(types);
		StringConverter<Type> typeConverter = new StringConverter<Type>() {
			@Override
			public String toString(Type type) {
			if(type==null)
				return "";
			else
				return type.toString();
			}
			@Override
			public Type fromString(String s) {
				if(!s.isEmpty()){
					for (Type type : types) {
						if (s.equals(type.getName())){
							return type;
						}
					}
				}
				return null;
			}
		};
		cmbType.setConverter(typeConverter);
		Status[] statuss =  (Status[]) StatusService.getService().getAll();
		cmbStatus.getItems().addAll(statuss);
		StringConverter<Status> statusConverter = new StringConverter<Status>() {
			@Override
			public String toString(Status status) {
			if(status==null)
				return "";
			else
				return status.toString();
			}
			@Override
			public Status fromString(String s) {
				if(!s.isEmpty()){
					for (Status status : statuss) {
						if (s.equals(status.getName())){
							return status;
						}
					}
				}
				return null;
			}
		};
		cmbStatus.setConverter(statusConverter);
		init();
	}
	protected void init(){
		System.out.println("Invoked from Generic Controller");
	}
	protected Product toObject(boolean isEdit){
		Product product= new Product();
		try {
			if(isEdit) {
				product.setId(Integer.parseInt(txtId.getText()));
			}
			product.setProductname(txtProductname.getText());
			//product.setLastname(txtLastname.getText());
			//product.setEmail(txtEmail.getText());
			//product.setPhoneNumber(txtPhoneNumber.getText());
			//product.setHireDate(toDate(dtHireDate.getValue()));
			Category category = cmbCategory.getSelectionModel().getSelectedItem();
			product.setCategoryId(category.getId());
			product.setCategoryName(category.getName());
			Warehouse warehouse = cmbWarehouse.getSelectionModel().getSelectedItem();
			product.setWarehouseId(warehouse.getId());
			product.setWarehouseName(warehouse.getName());
			StockLevel stockLevel = cmbStockLevel.getSelectionModel().getSelectedItem();
			product.setStockLevelId(stockLevel.getId());
			product.setStockLevelName(stockLevel.getName());
			Type type = cmbType.getSelectionModel().getSelectedItem();
			product.setTypeId(type.getId());
			product.setTypeName(type.getName());
			Status status = cmbStatus.getSelectionModel().getSelectedItem();
			product.setStatusId(status.getId());
			product.setStatusName(status.getName());
			//product.setAddress(txtAddress.getText());
			//product.setCountry(txtCountry.getText());
			//product.setState(txtState.getText());
			//product.setCity(txtCity.getText());
			//product.setDateOfBirth(toDate(dtDateOfBirth.getValue()));
			product.setPrice(Double.parseDouble(txtPrice.getText()));
		}catch (Exception e){
			showErrorDialog("Error" ,e.getMessage());
		}
		return product;
	}
	protected void setFields(String action){
		String formattedDate;
		Product product = GenericProductController.selectedItem;
		SimpleDateFormat formatter = new SimpleDateFormat("mm/dd/yyyy", Locale.ENGLISH);
		txtId.setText(Integer.toString(product.getId()));
		txtProductname.setText(product.getProductname());
		//txtLastname.setText(product.getLastname());
		//txtEmail.setText(product.getEmail());
		//txtPhoneNumber.setText(product.getPhoneNumber());
		//dtHireDate.setValue(toLocalDate(product.getHireDate()));
		Category category = CategoryService.getService().get(product.getCategoryId());
		cmbCategory.getSelectionModel().select(category);
		if(action.equals("Create") || action.equals("Edit")){
			cmbCategory.setVisible(true);
			txtCategoryName.setVisible(false);
			cmbCategory.getSelectionModel().select(category);
		}
		else{
			cmbCategory.setVisible(false);
			txtCategoryName.setVisible(true);
			txtCategoryName.setText(category.getName());
		}
		txtCategoryName.setText(product.getCategoryName());
		Warehouse warehouse = WarehouseService.getService().get(product.getWarehouseId());
		cmbWarehouse.getSelectionModel().select(warehouse);
		if(action.equals("Create") || action.equals("Edit")){
			cmbWarehouse.setVisible(true);
			txtWarehouseName.setVisible(false);
			cmbWarehouse.getSelectionModel().select(warehouse);
		}
		else{
			cmbWarehouse.setVisible(false);
			txtWarehouseName.setVisible(true);
			txtWarehouseName.setText(warehouse.getName());
		}
		txtWarehouseName.setText(product.getWarehouseName());
		StockLevel stockLevel = StockLevelService.getService().get(product.getStockLevelId());
		cmbStockLevel.getSelectionModel().select(stockLevel);
		if(action.equals("Create") || action.equals("Edit")){
			cmbStockLevel.setVisible(true);
			txtStockLevelName.setVisible(false);
			cmbStockLevel.getSelectionModel().select(stockLevel);
		}
		else{
			cmbStockLevel.setVisible(false);
			txtStockLevelName.setVisible(true);
			txtStockLevelName.setText(stockLevel.getName());
		}
		txtStockLevelName.setText(product.getStockLevelName());
		Type type = TypeService.getService().get(product.getTypeId());
		cmbType.getSelectionModel().select(type);
		if(action.equals("Create") || action.equals("Edit")){
			cmbType.setVisible(true);
			txtTypeName.setVisible(false);
			cmbType.getSelectionModel().select(type);
		}
		else{
			cmbType.setVisible(false);
			txtTypeName.setVisible(true);
			txtTypeName.setText(type.getName());
		}
		txtTypeName.setText(product.getTypeName());
		Status status = StatusService.getService().get(product.getStatusId());
		cmbStatus.getSelectionModel().select(status);
		if(action.equals("Create") || action.equals("Edit")){
			cmbStatus.setVisible(true);
			txtStatusName.setVisible(false);
			cmbStatus.getSelectionModel().select(status);
		}
		else{
			cmbStatus.setVisible(false);
			txtStatusName.setVisible(true);
			txtStatusName.setText(status.getName());
		}
		txtStatusName.setText(product.getStatusName());
		//txtAddress.setText(product.getAddress());
		//txtCountry.setText(product.getCountry());
		//txtState.setText(product.getState());
		//txtCity.setText(product.getCity());
		//dtDateOfBirth.setValue(toLocalDate(product.getDateOfBirth()));
		txtPrice.setText(Double.toString(product.getPrice()));
	}

	protected void clearFields(String action){
		txtId.setText("");
		//txtFirstname.setText("");
		//txtLastname.setText("");
		//txtEmail.setText("");
		//txtPhoneNumber.setText("");
		//dtHireDate.setText("");
		cmbCategory.getSelectionModel().clearSelection();
		txtCategoryName.setText("");
		if(action.equals("Create") || action.equals("Edit")){
			cmbCategory.setVisible(true);
			txtCategoryName.setVisible(false);
		}
		else{
			cmbCategory.setVisible(false);
			txtCategoryName.setVisible(true);
		}
		//txtCategoryName.setText("");
		cmbWarehouse.getSelectionModel().clearSelection();
		txtWarehouseName.setText("");
		if(action.equals("Create") || action.equals("Edit")){
			cmbWarehouse.setVisible(true);
			txtWarehouseName.setVisible(false);
		}
		else{
			cmbWarehouse.setVisible(false);
			txtWarehouseName.setVisible(true);
		}
		//txtwarehouseName.setText("");
		cmbStockLevel.getSelectionModel().clearSelection();
		txtStockLevelName.setText("");
		if(action.equals("Create") || action.equals("Edit")){
			cmbStockLevel.setVisible(true);
			txtStockLevelName.setVisible(false);
		}
		else{
			cmbStockLevel.setVisible(false);
			txtStockLevelName.setVisible(true);
		}
		//txtstocklevelName.setText("");
		cmbType.getSelectionModel().clearSelection();
		txtTypeName.setText("");
		if(action.equals("Create") || action.equals("Edit")){
			cmbType.setVisible(true);
			txtTypeName.setVisible(false);
		}
		else{
			cmbType.setVisible(false);
			txtTypeName.setVisible(true);
		}
		//txttypeName.setText("");
		cmbStatus.getSelectionModel().clearSelection();
		txtStatusName.setText("");
		if(action.equals("Create") || action.equals("Edit")){
			cmbStatus.setVisible(true);
			txtStatusName.setVisible(false);
		}
		else{
			cmbStatus.setVisible(false);
			txtStatusName.setVisible(true);
		}
		//txtStatusName.setText("");
		//txtAddress.setText("");
		//txtCountry.setText("");
		//txtState.setText("");
		//txtCity.setText("");
		//dtDateOfBirth.setText("");
		//txtSalary.setText("");
	}

	protected void enableFields(boolean enable){
		txtProductname.editableProperty().set(enable);
		//.editableProperty().set(enable);
		//txtEmail.editableProperty().set(enable);
		//txtPhoneNumber.editableProperty().set(enable);
		//dtHireDate.editableProperty().set(enable);
		cmbCategory.editableProperty().set(enable);
		txtCategoryName.editableProperty().set(enable);
		txtCategoryName.editableProperty().set(enable);
		cmbWarehouse.editableProperty().set(enable);
		txtWarehouseName.editableProperty().set(enable);
		txtWarehouseName.editableProperty().set(enable);
		cmbStockLevel.editableProperty().set(enable);
		txtStockLevelName.editableProperty().set(enable);
		txtStockLevelName.editableProperty().set(enable);
		cmbType.editableProperty().set(enable);
		txtTypeName.editableProperty().set(enable);
		txtTypeName.editableProperty().set(enable);
		cmbStatus.editableProperty().set(enable);
		txtStatusName.editableProperty().set(enable);
		txtStatusName.editableProperty().set(enable);
		//txtAddress.editableProperty().set(enable);
		//txtCountry.editableProperty().set(enable);
		//txtState.editableProperty().set(enable);
		//txtCity.editableProperty().set(enable);
		//dtDateOfBirth.editableProperty().set(enable);
		txtPrice.editableProperty().set(enable);
	}

	public int getId(){
		return Integer.parseInt(txtId.getText());
	}

	protected void showErrorDialog(String message, String expandedMessage){
		Alert alert = new Alert(Alert.AlertType.ERROR);
		alert.setHeaderText(message);
		alert.getDialogPane().setExpandableContent(new ScrollPane(new TextArea(expandedMessage)));
		alert.showAndWait();
	}
	public void onBack(ActionEvent actionEvent) {
		Node node = ((Node) (actionEvent.getSource()));
		Window window = node.getScene().getWindow();
		window.hide();
		stage.setScene(manageScene);
		stage.show();
	}
	public void onClose(ActionEvent actionEvent) {
		Platform.exit();
	}
	LocalDate toLocalDate(Date date){
		Instant instant = date.toInstant();
		ZoneId z = ZoneId.of("Singapore");
		ZonedDateTime zdt = instant.atZone( z );
		return zdt.toLocalDate();
	}
	protected Date toDate(LocalDate ld){
		ZoneId z = ZoneId.of("Singapore");
		ZonedDateTime zdt = ld.atStartOfDay(z);
		Instant instant  = zdt.toInstant();
		return Date.from(instant);
	}
}

