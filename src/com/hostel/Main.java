package com.hostel;

import com.formdev.flatlaf.intellijthemes.materialthemeuilite.FlatMaterialDarkerIJTheme;

public class Main {
    public static void main(String[] args) {

        FlatMaterialDarkerIJTheme.setup();   // apply theme

        new ChooseLogin();                   // open login page
    }
}
