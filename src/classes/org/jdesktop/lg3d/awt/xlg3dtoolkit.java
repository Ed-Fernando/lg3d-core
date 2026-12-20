/**
 * Project Looking Glass
 *
 * $RCSfile: xlg3dtoolkit.java,v $
 *
 * Copyright (c) 2004, Sun Microsystems, Inc., All Rights Reserved
 *
 * Redistributions in source code form must reproduce the above
 * copyright and this condition.
 *
 * The contents of this file are subject to the GNU General Public
 * License, Version 2 (the "License"); you may not use this file
 * except in compliance with the License. A copy of the License is
 * available at http://www.opensource.org/licenses/gpl-license.php.
 *
 * $Revision: 1.2 $
 * $Date: 2007-03-22 08:38:21 $
 * $State: Exp $
 */

package org.jdesktop.lg3d.awt;

import java.util.logging.Level;
import java.util.logging.Logger;
import org.jdesktop.lg3d.toolkit.lg3dtoolkit;
import org.jdesktop.lg3d.toolkit.NonLGJFrame;
import org.jdesktop.lg3d.toolkit.NonLGJWindow;

/**
 *
 * @author paulby
 */
// ignore warnings against getFontist(), getFontMetrics() and getFontPeer()
@SuppressWarnings("deprecation")
public class xlg3dtoolkit extends sun.awt.UNIXToolkit implements lg3dtoolkit {
    private Logger logger = Logger.getLogger("lg.awt.peer.toolkit");
    private Lg3dToolkitImpl toolkitImpl;
    private boolean lg3dOnly;
    private sun.awt.X11.XToolkit targetToolkit;

    public xlg3dtoolkit() {
	toolkitImpl = new Lg3dToolkitImpl(this);
	lg3dOnly = false;
    }

    private synchronized sun.awt.X11.XToolkit getTarget() {
        if (targetToolkit == null) {
            try {
                targetToolkit = new sun.awt.X11.XToolkit();
            } catch (Throwable t) {
                logger.log(Level.WARNING, "Failed to instantiate XToolkit: " + t.getMessage());
            }
        }
        return targetToolkit;
    }

    /*
     * Implementation on the "lg3dtoolkit" interface...
     */
    public boolean enableLg3d(ClassLoader classLoader) {
	lg3dOnly = toolkitImpl.enableLg3d(classLoader);
	return lg3dOnly;
    }

    public ClassLoader getLg3dClassLoader() {
	return toolkitImpl.getLg3dClassLoader();
    }

    /*
     * Overridden methods...
     */
    public java.awt.peer.FramePeer createFrame(java.awt.Frame frame) throws java.awt.HeadlessException {
        if (lg3dOnly && !(frame instanceof NonLGJFrame))
	    return toolkitImpl.createFrame(frame);

        logger.info("createFrame " + frame.getClass());
        sun.awt.X11.XToolkit target = getTarget();
	return (target != null) ? target.createFrame(frame) : toolkitImpl.createFrame(frame);
    }
    
    public java.awt.peer.WindowPeer createWindow(java.awt.Window window) throws java.awt.HeadlessException {
        if (lg3dOnly && !(window instanceof NonLGJWindow))
	    return toolkitImpl.createWindow(window);

        logger.info("createWindow " + window.getClass());
        sun.awt.X11.XToolkit target = getTarget();
        return (target != null) ? target.createWindow(window) : toolkitImpl.createWindow(window);
    }

    public java.awt.peer.LightweightPeer createComponent(java.awt.Component target) {
	java.awt.peer.LightweightPeer lwp = super.createComponent(target);

        if (lg3dOnly && (target instanceof javax.swing.JComponent))
	    return toolkitImpl.createComponent(target, lwp);

	logger.info("createComponent " + target.getClass());
        return lwp;
    }

    public java.awt.Dimension getScreenSize() throws java.awt.HeadlessException {
	if (lg3dOnly)
	    return toolkitImpl.getScreenSize();

        logger.info("getScreenSize");
        sun.awt.X11.XToolkit target = getTarget();
	return (target != null) ? target.getScreenSize() : new java.awt.Dimension(1024, 768);
    }

    public java.awt.peer.DialogPeer createDialog(java.awt.Dialog dialog) throws java.awt.HeadlessException {
	if (lg3dOnly)
	    return toolkitImpl.createDialog(dialog);

        logger.info("createDialog");
        sun.awt.X11.XToolkit target = getTarget();
	return (target != null) ? target.createDialog(dialog) : toolkitImpl.createDialog(dialog);
    }

    static boolean reportedgetSystemEventQueueImpl = false;
    protected java.awt.EventQueue getSystemEventQueueImpl() {
	if (lg3dOnly) {
	    if (!reportedgetSystemEventQueueImpl) {
		logger.info("getSystemEventQueueImpl");
		reportedgetSystemEventQueueImpl = true;
	    }
	}
        return super.getSystemEventQueueImpl();
    }

    public java.awt.peer.KeyboardFocusManagerPeer getKeyboardFocusManagerPeer() throws java.awt.HeadlessException {
        java.awt.peer.KeyboardFocusManagerPeer peer = null;
        sun.awt.X11.XToolkit target = getTarget();
        if (target != null) {
            try {
                peer = target.getKeyboardFocusManagerPeer();
            } catch (Exception e) {
                logger.fine("Failed to get X11 focus peer: " + e);
            }
        }
        return toolkitImpl.createKeyboardFocusManagerPeer(peer);
    }

    /*
     * Pass through methods... (logging added)
     */
    public void beep() {
	logger.info("beep");
        sun.awt.X11.XToolkit target = getTarget();
        if (target != null) target.beep();
    }

    public java.awt.Image createImage(java.awt.image.ImageProducer imageProducer) {
        logger.info("createImage");
        return super.createImage(imageProducer);
    }

    public java.awt.Image createImage(String str) {
        logger.info("createImage");
        return super.createImage(str);
    }

    public java.awt.Image createImage(java.net.URL uRL) {
        logger.info("createImage");
        return super.createImage(uRL);
    }

    public java.awt.Image createImage(byte[] values, int param, int param2) {
        logger.info("createImage");
        return super.createImage(values, param, param2);
    }

    public java.awt.peer.PopupMenuPeer createPopupMenu(java.awt.PopupMenu popupMenu) throws java.awt.HeadlessException {
        logger.info("createPopupMenu");
        sun.awt.X11.XToolkit target = getTarget();
        return (target != null) ? target.createPopupMenu(popupMenu) : null;
    }

    public java.awt.image.ColorModel getColorModel() throws java.awt.HeadlessException {
        logger.info("getColorModel");
        sun.awt.X11.XToolkit target = getTarget();
        return (target != null) ? target.getColorModel() : java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice().getDefaultConfiguration().getColorModel();
    }
    
    @SuppressWarnings("deprecation")
    public String[] getFontList() {
        logger.info("getFontList");
        sun.awt.X11.XToolkit target = getTarget();
        return (target != null) ? target.getFontList() : new String[0];
    }

    @SuppressWarnings("deprecation")
    public java.awt.FontMetrics getFontMetrics(java.awt.Font font) {
        logger.info("getFontMetrics");
        sun.awt.X11.XToolkit target = getTarget();
        return (target != null) ? target.getFontMetrics(font) : null;
    }
    
    @SuppressWarnings("deprecation")
    public java.awt.peer.FontPeer getFontPeer(String str, int param) {
        logger.info("getFontPeer");
        sun.awt.X11.XToolkit target = getTarget();
        return (target != null) ? target.getFontPeer(str, param) : null;
    }

    public java.awt.Image getImage(String str) {
        logger.info("getImage");
        return super.getImage(str);
    }

    public java.awt.Image getImage(java.net.URL uRL) {
        logger.info("getImage");
        return super.getImage(uRL);
    }

    public java.awt.PrintJob getPrintJob(java.awt.Frame frame, String str, java.util.Properties properties) {
        logger.info("getPrintJob");
        sun.awt.X11.XToolkit target = getTarget();
        return (target != null) ? target.getPrintJob(frame, str, properties) : null;
    }

    public int getScreenResolution() throws java.awt.HeadlessException {
        logger.info("getScreenResolution");
        sun.awt.X11.XToolkit target = getTarget();
        return (target != null) ? target.getScreenResolution() : 96;
    }

    public java.awt.datatransfer.Clipboard getSystemClipboard() throws java.awt.HeadlessException {
        logger.info("getSystemClipboard");
        sun.awt.X11.XToolkit target = getTarget();
        return (target != null) ? target.getSystemClipboard() : null;
    }

    public boolean prepareImage(java.awt.Image image, int param, int param2, java.awt.image.ImageObserver imageObserver) {
        logger.info("prepareImage");
        return super.prepareImage(image, param, param2, imageObserver);
    }

    public void sync() {
        logger.info("sync");
        super.sync();
    }
    
    public int checkImage(java.awt.Image image, int width, int height, java.awt.image.ImageObserver imageObserver) {
        logger.info("checkImage");
        return super.checkImage(image, width, height, imageObserver);
    }
    
    public void grab(java.awt.Window grabbedWindow) {
        if (lg3dOnly) {
            logger.warning("grab not implemented");
        } else {
            sun.awt.X11.XToolkit target = getTarget();
            if (target != null) target.grab(grabbedWindow);
        }
    }

    public void ungrab(java.awt.Window grabbedWindow) {
        if (lg3dOnly) {
            logger.warning("ungrab not implemented");
        } else {
            sun.awt.X11.XToolkit target = getTarget();
            if (target != null) target.ungrab(grabbedWindow);
        }
    }
    
    public java.awt.peer.ButtonPeer createButton(java.awt.Button button) throws java.awt.HeadlessException {
        logger.info("createButton");
        if (lg3dOnly) throw new RuntimeException("Not Implemented");
        sun.awt.X11.XToolkit target = getTarget();
        return (target != null) ? target.createButton(button) : null;
    }

    public java.awt.peer.CanvasPeer createCanvas(java.awt.Canvas canvas) {
        logger.info("createCanvas");
        if (lg3dOnly) throw new RuntimeException("Not Implemented");
        sun.awt.X11.XToolkit target = getTarget();
        return (target != null) ? target.createCanvas(canvas) : null;
    }

    public java.awt.peer.CheckboxPeer createCheckbox(java.awt.Checkbox checkbox) throws java.awt.HeadlessException {
        logger.info("createCheckbox");
        if (lg3dOnly) throw new RuntimeException("Not Implemented");
        sun.awt.X11.XToolkit target = getTarget();
        return (target != null) ? target.createCheckbox(checkbox) : null;
    }

    public java.awt.peer.CheckboxMenuItemPeer createCheckboxMenuItem(java.awt.CheckboxMenuItem checkboxMenuItem) throws java.awt.HeadlessException {
        logger.info("createCheckboxMenuItem");
        if (lg3dOnly) throw new RuntimeException("Not Implemented");
        sun.awt.X11.XToolkit target = getTarget();
        return (target != null) ? target.createCheckboxMenuItem(checkboxMenuItem) : null;
    }

    public java.awt.peer.ChoicePeer createChoice(java.awt.Choice choice) throws java.awt.HeadlessException {
        logger.info("createChoice");
        if (lg3dOnly) throw new RuntimeException("Not Implemented");
        sun.awt.X11.XToolkit target = getTarget();
        return (target != null) ? target.createChoice(choice) : null;
    }

    public java.awt.dnd.peer.DragSourceContextPeer createDragSourceContextPeer(java.awt.dnd.DragGestureEvent dragGestureEvent) throws java.awt.dnd.InvalidDnDOperationException {
        logger.info("createDragSourceContextPeer");
        if (lg3dOnly) throw new RuntimeException("Not Implemented");
        sun.awt.X11.XToolkit target = getTarget();
        return (target != null) ? target.createDragSourceContextPeer(dragGestureEvent) : null;
    }

    public java.awt.peer.FileDialogPeer createFileDialog(java.awt.FileDialog fileDialog) throws java.awt.HeadlessException {
        logger.info("createFileDialog");
        if (lg3dOnly) throw new RuntimeException("Not Implemented");
        sun.awt.X11.XToolkit target = getTarget();
        return (target != null) ? target.createFileDialog(fileDialog) : null;
    }

    public java.awt.peer.LabelPeer createLabel(java.awt.Label label) throws java.awt.HeadlessException {
        logger.info("createLabel");
        if (lg3dOnly) throw new RuntimeException("Not Implemented");
        sun.awt.X11.XToolkit target = getTarget();
        return (target != null) ? target.createLabel(label) : null;
    }

    public java.awt.peer.ListPeer createList(java.awt.List list) throws java.awt.HeadlessException {
        logger.info("createList");
        if (lg3dOnly) throw new RuntimeException("Not Implemented");
        sun.awt.X11.XToolkit target = getTarget();
        return (target != null) ? target.createList(list) : null;
    }

    public java.awt.peer.MenuPeer createMenu(java.awt.Menu menu) throws java.awt.HeadlessException {
        logger.info("createMenu");
        if (lg3dOnly) throw new RuntimeException("Not Implemented");
        sun.awt.X11.XToolkit target = getTarget();
        return (target != null) ? target.createMenu(menu) : null;
    }

    public java.awt.peer.MenuBarPeer createMenuBar(java.awt.MenuBar menuBar) throws java.awt.HeadlessException {
        logger.info("createMenuBar");
        if (lg3dOnly) throw new RuntimeException("Not Implemented");
        sun.awt.X11.XToolkit target = getTarget();
        return (target != null) ? target.createMenuBar(menuBar) : null;
    }

    public java.awt.peer.MenuItemPeer createMenuItem(java.awt.MenuItem menuItem) throws java.awt.HeadlessException {
        logger.info("createMenuItem");
        if (lg3dOnly) throw new RuntimeException("Not Implemented");
        sun.awt.X11.XToolkit target = getTarget();
        return (target != null) ? target.createMenuItem(menuItem) : null;
    }

    public java.awt.peer.PanelPeer createPanel(java.awt.Panel panel) {
        logger.info("createPanel");
        if (lg3dOnly) throw new RuntimeException("Not Implemented");
        sun.awt.X11.XToolkit target = getTarget();
        return (target != null) ? target.createPanel(panel) : null;
    }

    public java.awt.peer.ScrollPanePeer createScrollPane(java.awt.ScrollPane scrollPane) throws java.awt.HeadlessException {
        logger.info("createScrollPane");
        if (lg3dOnly) throw new RuntimeException("Not Implemented");
        sun.awt.X11.XToolkit target = getTarget();
        return (target != null) ? target.createScrollPane(scrollPane) : null;
    }

    public java.awt.peer.ScrollbarPeer createScrollbar(java.awt.Scrollbar scrollbar) throws java.awt.HeadlessException {
        logger.info("createScrollbar");
        if (lg3dOnly) throw new RuntimeException("Not Implemented");
        sun.awt.X11.XToolkit target = getTarget();
        return (target != null) ? target.createScrollbar(scrollbar) : null;
    }

    public java.awt.peer.TextAreaPeer createTextArea(java.awt.TextArea textArea) throws java.awt.HeadlessException {
        logger.info("createTextArea");
        if (lg3dOnly) throw new RuntimeException("Not Implemented");
        sun.awt.X11.XToolkit target = getTarget();
        return (target != null) ? target.createTextArea(textArea) : null;
    }

    public java.awt.peer.TextFieldPeer createTextField(java.awt.TextField textField) throws java.awt.HeadlessException {
        logger.info("createTextField");
        if (lg3dOnly) throw new RuntimeException("Not Implemented");
        sun.awt.X11.XToolkit target = getTarget();
        return (target != null) ? target.createTextField(textField) : null;
    }

    @SuppressWarnings("unchecked")
    public java.util.Map<java.awt.font.TextAttribute, ?> mapInputMethodHighlight(java.awt.im.InputMethodHighlight inputMethodHighlight) {
        logger.info("mapInputMethodHighlight");
        if (lg3dOnly) throw new RuntimeException("Not Implemented");
        sun.awt.X11.XToolkit target = getTarget();
        return (target != null) ? target.mapInputMethodHighlight(inputMethodHighlight) : null;
    }

    /*
     * Required abstract methods from SunToolkit / UNIXToolkit / Toolkit
     */
    protected int getScreenWidth() {
        return getScreenSize().width;
    }

    protected int getScreenHeight() {
        return getScreenSize().height;
    }

    protected boolean syncNativeQueue(long timeout) {
        return true;
    }

    public java.awt.im.spi.InputMethodDescriptor getInputMethodAdapterDescriptor() throws java.awt.AWTException {
        sun.awt.X11.XToolkit target = getTarget();
        return (target != null) ? target.getInputMethodAdapterDescriptor() : null;
    }

    public boolean isDesktopSupported() {
        sun.awt.X11.XToolkit target = getTarget();
        return (target != null) ? target.isDesktopSupported() : false;
    }

    public boolean isTraySupported() {
        sun.awt.X11.XToolkit target = getTarget();
        return (target != null) ? target.isTraySupported() : false;
    }

    public java.awt.peer.TrayIconPeer createTrayIcon(java.awt.TrayIcon trayIcon) throws java.awt.HeadlessException, java.awt.AWTException {
        sun.awt.X11.XToolkit target = getTarget();
        return (target != null) ? target.createTrayIcon(trayIcon) : null;
    }

    public java.awt.peer.SystemTrayPeer createSystemTray(java.awt.SystemTray systemTray) {
        sun.awt.X11.XToolkit target = getTarget();
        return (target != null) ? target.createSystemTray(systemTray) : null;
    }

    public java.awt.peer.RobotPeer createRobot(java.awt.Robot robot, java.awt.GraphicsDevice device) throws java.awt.AWTException {
        sun.awt.X11.XToolkit target = getTarget();
        return (target != null) ? target.createRobot(robot, device) : null;
    }

    protected java.awt.peer.DesktopPeer createDesktopPeer(java.awt.Desktop target) throws java.awt.HeadlessException {
        sun.awt.X11.XToolkit xTarget = getTarget();
        return (xTarget != null) ? xTarget.createDesktopPeer(target) : null;
    }

    public boolean isModalityTypeSupported(java.awt.Dialog.ModalityType modalityType) {
        sun.awt.X11.XToolkit target = getTarget();
        return (target != null) ? target.isModalityTypeSupported(modalityType) : true;
    }

    public boolean isModalExclusionTypeSupported(java.awt.Dialog.ModalExclusionType modalExclusionType) {
        sun.awt.X11.XToolkit target = getTarget();
        return (target != null) ? target.isModalExclusionTypeSupported(modalExclusionType) : true;
    }

    public java.awt.peer.FramePeer createLightweightFrame(sun.awt.LightweightFrame target) {
        sun.awt.X11.XToolkit xTarget = getTarget();
        return (xTarget != null) ? xTarget.createLightweightFrame(target) : null;
    }

    public sun.awt.datatransfer.DataTransferer getDataTransferer() {
        sun.awt.X11.XToolkit target = getTarget();
        return (target != null) ? target.getDataTransferer() : null;
    }
}
