
import javax.swing.*;
import java.io.*;
import java.nio.file.Path;

public class JavaTextEditor {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Text Editor");

        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");
        JMenu editMenu = new JMenu("Edit");
        JMenu helpMenu = new JMenu("Help");

        JMenuItem openItem = new JMenuItem("Open");
        JMenuItem saveItem = new JMenuItem("Save");
        JMenuItem saveAsItem = new JMenuItem("Save As");
        JMenuItem exitItem = new JMenuItem("Exit");

        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.add(saveAsItem);
        fileMenu.add(exitItem);

        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        menuBar.add(helpMenu);

        JTextArea textArea = new JTextArea();

        // OPEN FILE EVENT
        openItem.addActionListener(e -> {

            JFileChooser fOpen = new JFileChooser();

            fOpen.setDialogTitle("Open File");

            fOpen.setAcceptAllFileFilterUsed(false);
            fOpen.addChoosableFileFilter(new FileTypeFilter());

            fOpen.setFileSelectionMode(JFileChooser.FILES_ONLY);

            int result = fOpen.showOpenDialog(frame);

            if (result == JFileChooser.APPROVE_OPTION) {

                try {

                    File file = fOpen.getSelectedFile();

                    BufferedReader br = new BufferedReader(
                        new FileReader(file.getPath())
                    );

                    String line;

                    textArea.setText("");

                    while ((line = br.readLine()) != null) {

                        textArea.append(line + "\n");

                    }

                    br.close();

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(
                        frame, ex.getMessage()
                    );

                }
            }
        });


        // SAVE FILE EVENT
        saveItem.addActionListener(e -> {

            JFileChooser fs = new JFileChooser();

            fs.setDialogTitle("Save a File");

            fs.addChoosableFileFilter(new FileTypeFilter());

            fs.setAcceptAllFileFilterUsed(false);

            int result = fs.showSaveDialog(frame);

            if (result == JFileChooser.APPROVE_OPTION) {

                String cont = textArea.getText();

                Path path = java.nio.file.Paths.get(
                    fs.getSelectedFile().getPath()
                );

                File f = path.toFile();

                try {

                    PrintWriter fw = new PrintWriter(
                        new BufferedWriter(
                            new FileWriter(f, false)
                        )
                    );

                    fw.write(cont);

                    fw.flush();

                    fw.close();

                    JOptionPane.showMessageDialog(
                        frame, "File saved successfully!"
                    );

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(
                        frame, ex.getMessage()
                    );

                }
            }
        });




// SAVE AS FILE EVENT
saveAsItem.addActionListener(e -> {

    JFileChooser fs = new JFileChooser();

    fs.setDialogTitle("Save As");

    fs.addChoosableFileFilter(new FileTypeFilter());
    fs.setAcceptAllFileFilterUsed(false);

    int result = fs.showSaveDialog(frame);

    if (result == JFileChooser.APPROVE_OPTION) {

        File file = fs.getSelectedFile();

        // Add .txt extension if missing
        if (!file.getName().toLowerCase().endsWith(".txt")) {
            file = new File(file.getAbsolutePath() + ".txt");
        }

        String content = textArea.getText();

        try (PrintWriter writer = new PrintWriter(
                new BufferedWriter(new FileWriter(file)))) {

            writer.write(content);

            JOptionPane.showMessageDialog(
                frame, "File saved successfully!"
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                frame, ex.getMessage()
            );
        }
    }
});


       
// EXIT EVENT
exitItem.addActionListener(e -> {

    int choice = JOptionPane.showConfirmDialog(
        frame,
        "Are you sure you want to exit?",
        "Exit Confirmation",
        JOptionPane.YES_NO_OPTION
    );

    if (choice == JOptionPane.YES_OPTION) {
        System.exit(0);
    }
});


        JScrollPane scrollPane = new JScrollPane(textArea);

        frame.setJMenuBar(menuBar);
        frame.add(scrollPane);

        frame.setSize(700, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
