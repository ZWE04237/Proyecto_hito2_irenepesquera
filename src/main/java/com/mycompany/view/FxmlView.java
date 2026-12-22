package com.mycompany.view;

import java.util.ResourceBundle;

public enum FxmlView {
	ADMIN {
		@Override
		public String getTitle() {
			return getStringFromResourceBundle("inicio.title");
		}

		@Override
		public String getFxmlFile() {
			return "/fxml/InicioAdmin.fxml";
		}
	},
	CIRUGIA {
		@Override
		public String getTitle() {
			return getStringFromResourceBundle("inicio.title");
		}

		@Override
		public String getFxmlFile() {
			return "/fxml/InicioCirugia.fxml";
		}
	},
	ENFERMERIA {
		@Override
		public String getTitle() {
			return getStringFromResourceBundle("inicio.title");
		}

		@Override
		public String getFxmlFile() {
			return "/fxml/InicioEnfermeria.fxml";
		}
	},
	SECRETARIADO {
		@Override
		public String getTitle() {
			return getStringFromResourceBundle("inicio.title");
		}

		@Override
		public String getFxmlFile() {
			return "/fxml/InicioSecretariado.fxml";
		}
	},
	LOGIN {
		@Override
		public String getTitle() {
			return getStringFromResourceBundle("login.title");
		}

		@Override
		public String getFxmlFile() {
			return "/fxml/Login.fxml";
		}
	};

	public abstract String getTitle();

	public abstract String getFxmlFile();

	String getStringFromResourceBundle(String key) {
		return ResourceBundle.getBundle("Bundle").getString(key);
	}
}
