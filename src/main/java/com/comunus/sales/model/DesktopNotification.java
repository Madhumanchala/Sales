package com.comunus.sales.model;

import java.awt.*;
import java.awt.TrayIcon.MessageType;

public class DesktopNotification {
    public static void main(String[] args) throws AWTException {
        if (SystemTray.isSupported()) {
        	DesktopNotification td = new DesktopNotification();
            td.displayTray();
        } else {
            System.err.println("System tray not supported!");
        }
    }

    public void displayTray() throws AWTException {
        //Obtain only one instance of the SystemTray object
       SystemTray tray = SystemTray.getSystemTray();

        //If the icon is a file
        Image image = Toolkit.getDefaultToolkit().createImage("logo.svg");
        //Alternative (if the icon is on the classpath):
        //Image image = Toolkit.getDefaultToolkit().createImage(getClass().getResource("logo.svg"));

        TrayIcon trayIcon = new TrayIcon(image, "Tray Demo");
        //Let the system resize the image if needed
        trayIcon.setImageAutoSize(true);
        //Set tooltip text for the tray icon
        trayIcon.setToolTip("System tray icon demo");
        tray.add(trayIcon);

        trayIcon.displayMessage("Reminder", "notification demo", MessageType.NONE);
    }
}
