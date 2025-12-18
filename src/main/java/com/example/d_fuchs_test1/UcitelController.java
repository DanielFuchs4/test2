package com.example.d_fuchs_test1;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;

public class UcitelController {

    Ucitel ucitel1 = new Ucitel("Mgr. Novák", "Matematika", 7);
    Ucitel ucitel2 = new Ucitel("Mgr. Lavička", "Český jazyk", 3);
    Ucitel ucitel3 = new Ucitel("Bc. Kos", "Angličtina", 5);
    Ucitel ucitel4 = new Ucitel("Mgr. Newton", "Fyzika", 8);
    Ucitel ucitel5 = new Ucitel("Bc. Bota", "Tělesná výchova", 10);
    Ucitel ucitel6 = new Ucitel("Dr. Koště", "Biologie", 1);

    @FXML
    private ListView<String> ucitelListView;
    @FXML
    private void handleAdd(){
        ucitelListView.getItems().add(ucitel1.getJmeno());
        ucitelListView.getItems().add(ucitel2.getJmeno());
        ucitelListView.getItems().add(ucitel3.getJmeno());
        ucitelListView.getItems().add(ucitel4.getJmeno());
        ucitelListView.getItems().add(ucitel5.getJmeno());
        ucitelListView.getItems().add(ucitel6.getJmeno());
    }



}
