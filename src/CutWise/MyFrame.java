package CutWise;

import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.io.source.ByteArrayOutputStream;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Image;


import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.image.BufferedImage;
import java.io.File;


import java.awt.Graphics2D;



public class MyFrame extends JFrame implements ActionListener {

    JFrame frame;
    JScrollPane scroll1,scroll2;

    JTextField[] posi = new JTextField[15];
    JLabel[] labels = new JLabel[15];
    JLabel[] lab = new JLabel[4];
    JLabel[] enzyme_name = new JLabel[15];
    JLabel[] enzyme_cut = new JLabel[15];
    JButton[] btn = new JButton[5];
    JTextArea[] txtar = new JTextArea[7];
    JCheckBox[] checkbox = new JCheckBox[15];
    JPanel[] panels = new JPanel[6];

    JLabel label0;JLabel label1;JLabel label2;JLabel label3;

    JTextArea dnaBox;

    JCheckBox box1;JCheckBox box2;JCheckBox box3;JCheckBox box4;JCheckBox box5;JCheckBox box6;JCheckBox box7;JCheckBox box8;
    JCheckBox box9;JCheckBox box10;JCheckBox box11;JCheckBox box12;JCheckBox box13;JCheckBox box14;JCheckBox box15;

    JFileChooser inputf;
    String finInp = "";
    String placeholder = "";
    String len = "";
    String header = "";
    JTextField txtb;
    JTextField txtbb;

    MyFrame() {

        ImageIcon icon = new ImageIcon("res-bg.png");
        ImageIcon lgo = new ImageIcon("res-bg.png");

        frame = new JFrame();

        label0 = new JLabel();label1 = new JLabel();label2 = new JLabel();label3 = new JLabel();

        dnaBox = new JTextArea();
        inputf = new JFileChooser();

        box1 = new JCheckBox("EcoRI");box1.setBounds(10, 8, 70, 20);
        box2 = new JCheckBox("HindIII");box2.setBounds(10, 33, 70, 20);
        box3 = new JCheckBox("BamHI");box3.setBounds(85, 8, 70, 20);
        box4 = new JCheckBox("MspI");box4.setBounds(85, 33, 70, 20);
        box5 = new JCheckBox("NheI");box5.setBounds(160, 8, 70, 20);
        box6 = new JCheckBox("TaqI");box6.setBounds(160, 33, 70, 20);
        box7 = new JCheckBox("FseI");box7.setBounds(235, 8, 70, 20);
        box8 = new JCheckBox("PvuII");box8.setBounds(235, 33, 70, 20);
        box9 = new JCheckBox("AIuI");box9.setBounds(310, 8, 70, 20);
        box10 = new JCheckBox("KpnI");box10.setBounds(310, 33, 70, 20);
        box11 = new JCheckBox("NotI");box11.setBounds(10, 58, 70, 20);
        box12 = new JCheckBox("BgIII");box12.setBounds(85, 58, 70, 20);
        box13 = new JCheckBox("SmaI");box13.setBounds(160, 58, 70, 20);
        box14 = new JCheckBox("HaeIII");box14.setBounds(235, 58, 70, 20);
        box15 = new JCheckBox("BspMI");box15.setBounds(310, 58, 70, 20);

        //Input Sequence
        for(int j=0; j<txtar.length; j++)
        {
            txtar[j] = new JTextArea();txtar[j].setLineWrap(true);txtar[j].setWrapStyleWord(true); txtar[j].setEditable(false);
            txtar[j].setFocusable(false); txtar[j].setForeground(Color.BLUE); txtar[j].setOpaque(false);
            txtar[j].setFont(new Font("SansSerif", Font.PLAIN, 14));
        }


        txtar[5].setFocusable(false);txtar[5].setBounds(300, 25, 700, 90);
        txtar[5].setFont(new Font("SansSerif", Font.BOLD, 14));txtar[5].setForeground(Color.black);
        txtar[5].setText("CutWise performs precise DNA cut-site analysis, presents detailed restriction " +
                "enzyme profiles, and generates optimized recommendations." + "This tool ensures faster, more accurate " +
                "decision-making in molecular biology experiments.");

        txtar[6].setBounds(25, 5, 200, 55);txtar[6].setFont(new Font("SansSerif", Font.BOLD, 40));
        txtar[6].setForeground(Color.gray);txtar[6].setText("CutWise");

        txtar[0].setText("Template Sequence : ");txtar[0].setBounds(0, 10, 200, 40);

        txtar[1].setText("Length :");txtar[1].setBounds(140, 185, 60, 25);

        txtar[2].setText("File Ref. :");txtar[2].setBounds(140, 218, 60, 25);

        //SelectEnzyme
        txtar[3].setText("Select ResEnzyme : ");
        txtar[3].setBounds(0, 0, 200, 40);

        txtar[4].setText("Summery : ");
        txtar[4].setBounds(0, 3, 200, 25);

        //input box
        len = String.valueOf(finInp.length());

        txtb = new JTextField();txtb.setBounds(200, 185, 100, 25);txtb.setText(len + " bp");
        txtb.setEditable(false);

        txtbb = new JTextField();txtbb.setBounds(200, 218, 280, 25);txtbb.setText("");
        txtbb.setEditable(false);

        placeholder = "Enter DNA Sequence OR FASTA File";
        dnaBox.setLineWrap(true);dnaBox.setWrapStyleWord(true);dnaBox.setText(placeholder);dnaBox.setVisible(true);
        dnaBox.setEditable(true);dnaBox.setFont(new Font("SansSerif", Font.PLAIN, 12));dnaBox.setForeground(Color.gray);
        dnaBox.setBounds(10, 35, 580, 140);dnaBox.setBackground(Color.lightGray);
        finInp = dnaBox.getText();

        scroll1 = new JScrollPane(dnaBox);
        scroll1.setBounds(10, 35, 580, 140);

        dnaBox.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (dnaBox.getText().equals(placeholder)) {
                    dnaBox.setText("");
                    dnaBox.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (dnaBox.getText().isEmpty()) {
                    dnaBox.setText(placeholder);
                    dnaBox.setForeground(Color.gray);
                }
            }

        });

//button section
        for(int j = 0;  j<btn.length; j++){
            btn[j] = new JButton();
            btn[j].setBackground(new Color(135, 206, 235));
            btn[j].setEnabled(true);btn[j].setFocusable(true);btn[j].setFont(new Font("Arial", Font.BOLD, 11));
            btn[j].setForeground(Color.WHITE);btn[j].addActionListener(this);
        }

        btn[0].setSize(95, 25);btn[0].setText("Upload File");
        btn[0].setBounds(10, 220, 95, 25);

        btn[1].setText("Analyze");btn[1].setBounds(380, 580, 75, 25); btn[1].setSize(75, 25);

        btn[2].setText("Export");btn[2].setBounds(846, 580, 75, 25);btn[2].setVisible(false);
        btn[2].setSize(75, 25);

        btn[3].setText("Clear...");btn[3].setBounds(170, 580, 75, 25); btn[3].setSize(75, 25);

        btn[4].setSize(85, 25);btn[4].setText("Select All");btn[4].setBounds(390, 33, 85, 25);

        //Lebel Section

        label0.setSize(200, 200);
        label0.setIcon(lgo);label0.setVisible(true);
        label0.setBounds(10, -25, 200, 200);

        label1.setSize(130, 475);
        label1.setBounds(0, 25, 130, 475);

        label2.setSize(132, 475);
        label2.setBounds(128, 25, 132, 475);

        label3.setSize(130, 475);
        label3.setBounds(260, 25, 130, 475);

        for(int i=0; i<lab.length; i++)
        {
            lab[i]=new JLabel();lab[i].setBackground(Color.lightGray);
            lab[i].setOpaque(true); lab[i].setHorizontalAlignment(JLabel.CENTER);
        }

        lab[0].setSize(130, 25);lab[0].setBounds(0, 25, 130, 25);lab[0].setText("Enzyme Name");
        lab[0].setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, Color.BLACK));

        lab[1].setSize(130, 25);lab[1].setBounds(130, 25, 130, 25);lab[1].setText("Cutting Site");
        lab[1].setBorder(BorderFactory.createMatteBorder(2, 0, 2, 2, Color.BLACK));

        lab[2].setSize(600, 25);lab[2].setBounds(260, 25, 600, 25);lab[2].setText("Cutting Position");
        lab[2].setBorder(BorderFactory.createMatteBorder(2, 0, 2, 2, Color.BLACK));

        lab[3].setSize(482, 100);lab[3].setBounds(8, 20, 482, 100);lab[3].add(btn[4]);
        lab[3].add(box1);lab[3].add(box2);lab[3].add(box3);lab[3].add(box4);lab[3].add(box5);lab[3].add(box6);lab[3].add(box7);
        lab[3].add(box8);lab[3].add(box9);lab[3].add(box10);lab[3].add(box11);lab[3].add(box12);lab[3].add(box13);
        lab[3].add(box14);lab[3].add(box15);

        //Enzyme Name

        int adds = 0;
        for(int j = 0;  j<enzyme_name.length; j++){
            enzyme_name[j] = new JLabel();
            enzyme_name[j].setSize(130, 25);
            enzyme_name[j].setBackground(new Color(173, 216, 230)); enzyme_name[j].setOpaque(true);
            enzyme_name[j].setHorizontalAlignment(JLabel.CENTER);enzyme_name[j].setBounds(0, 50+adds, 130, 25);
            enzyme_name[j].setBorder(BorderFactory.createMatteBorder(0, 2, 2, 2, Color.BLACK));

            adds = adds + 25;
        }
        enzyme_name[0].setText("EcoRI");enzyme_name[1].setText("BamHI"); enzyme_name[2].setText("NheI");enzyme_name[3].setText("EseI");
        enzyme_name[4].setText("AluI");enzyme_name[5].setText("HindIII");enzyme_name[6].setText("MspI");enzyme_name[7].setText("TaqI");
        enzyme_name[8].setText("PvuII");enzyme_name[9].setText("KpnI");enzyme_name[10].setText("NotI");enzyme_name[11].setText("BgIII");
        enzyme_name[12].setText("SmaI"); enzyme_name[13].setText("HaeIII");enzyme_name[14].setText("BspMI");

        //Cutting Site
        int addss = 0;
        for(int j = 0;  j<enzyme_cut.length; j++){
            enzyme_cut[j] = new JLabel();
            enzyme_cut[j].setSize(130, 25);
            enzyme_cut[j].setBackground(new Color(173, 216, 230)); enzyme_cut[j].setOpaque(true);
            enzyme_cut[j].setHorizontalAlignment(JLabel.CENTER);enzyme_cut[j].setBounds(130, 50+addss, 130, 25);
            enzyme_cut[j].setBorder(BorderFactory.createMatteBorder(0, 0, 2, 2, Color.BLACK));

            addss = addss + 25;
        }
        enzyme_cut[0].setText("G↓AATTC");enzyme_cut[1].setText("A↓AGGCTT"); enzyme_cut[2].setText("GGCC↓GGCC");
        enzyme_cut[3].setText("GCTAG↓C");enzyme_cut[4].setText("AG↓CT");enzyme_cut[5].setText("A↓AGCTT");
        enzyme_cut[6].setText("C↓CGG");enzyme_cut[7].setText("TCGA↓");enzyme_cut[8].setText("CAG↓CTG");
        enzyme_cut[9].setText("GG↓CC");enzyme_cut[10].setText("ATGCA↓T");enzyme_cut[11].setText("GGTAC↓C");
        enzyme_cut[12].setText("GC↓GGCCG"); enzyme_cut[13].setText(" A↓GATCT");enzyme_cut[14].setText("CCC↓GGG");

        //Enzyme positon
        for (int i = 0; i <posi.length; i++) {
            posi[i] = new JTextField();
            posi[i].setSize(600, 24);
            posi[i].setBackground(new Color(173, 216, 230));
            posi[i].setBorder(BorderFactory.createMatteBorder(0, 0,0 , 2, Color.BLACK));
            posi[i].setText("");

            int add=0;

            for(int j = 0;  j<labels.length; j++){
                labels[j] = new JLabel();
                labels[j].setSize(600, 25);
                labels[j].setBackground(new Color(173, 216, 230)); labels[j].setOpaque(true);
                labels[j].setHorizontalAlignment(JLabel.CENTER);labels[j].setBounds(260, 50+add, 600, 25);
                labels[j].setBorder(BorderFactory.createMatteBorder(0, 0, 2, 2, Color.BLACK));

                add=add+25;
            }
        }

        labels[0].add(posi[0]);labels[1].add(posi[1]);labels[2].add(posi[2]);labels[3].add(posi[3]);labels[4].add(posi[4]);
        labels[5].add(posi[5]);labels[6].add(posi[6]);labels[7].add(posi[7]);labels[8].add(posi[8]);labels[9].add(posi[9]);
        labels[10].add(posi[10]);labels[11].add(posi[11]);labels[12].add(posi[12]);labels[13].add(posi[13]);labels[14].add(posi[14]);

        //Panel section
        for (int i = 0; i < panels.length; i++) {
            panels[i] = new JPanel();panels[i].setBackground(new Color(220, 230, 170));
        }
        panels[0].setSize(250, 50);panels[0].setBounds(420, 10, 250, 55);panels[0].add(txtar[6]);

        panels[1].setSize(170, 120);panels[1].setBounds(40, 15, 170, 125);panels[1].add( label0);
        panels[1].setLayout(null);

        panels[2].setSize(700, 100);panels[2].setBounds(250, 73, 700, 75);panels[2].add(txtar[5]);

        panels[3].setSize(600, 250);panels[3].setBounds(40, 180, 600, 250);panels[3].setLayout(null);
        panels[3].add(txtar[0]);panels[3].add(txtar[1]);panels[3].add(txtar[2]);panels[3].add(txtb);panels[3].add(txtbb);
        panels[3].add(scroll1);panels[3].add(btn[0]);

        panels[4].setSize(500, 105);panels[4].setBounds(40, 450, 500, 105);panels[4].setLayout(null);
        panels[4].add(lab[3]);panels[4].add(txtar[3]);

        panels[5].setSize(860, 425);panels[5].setBounds(60, 149, 860, 425);panels[5].setVisible(false);
        panels[5].add(txtar[4]);panels[5].add(label1);panels[5].add(label2);panels[5].add(label3);panels[5].add(lab[0]);
        panels[5].add(lab[1]);panels[5].add(lab[2]);panels[5].setLayout(null);

        for(int i=0; i<enzyme_name.length; i++){
            panels[5].add(enzyme_name[i]);
            panels[5].add(enzyme_cut[i]);
            panels[5].add(labels[i]);
        }

        //Frame section
        frame.setSize(1000, 700);
        frame.setVisible(true);
        frame.setResizable(false);
        frame.setTitle("CutWise-Enzyme Selection Simplified");
        frame.setLayout(null);
        frame.setIconImage(icon.getImage());
        frame.getContentPane().setBackground(new Color(220, 230, 170));
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.add(panels[0]);frame.add(panels[1]);frame.add(panels[2]);frame.add(panels[3]);frame.add(panels[4]);frame.add(panels[5]);
        frame.add(btn[1]);frame.add(btn[2]);frame.add(btn[3]);


        finInp = "";

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btn[0]) {
            dnaBox.setText("");
            finInp = "";
            FileNameExtensionFilter filter = new FileNameExtensionFilter("FASTA / Text Files (.fasta, " +
                    ".fa, .txt)", "fasta", "fa", "txt");
            inputf.setFileFilter(filter);
            int result = inputf.showOpenDialog(null);
            if (result == JFileChooser.APPROVE_OPTION) {
                File selectedFile = inputf.getSelectedFile();

                try {
                    // Read file content
                    finInp = new String(java.nio.file.Files.readAllBytes(selectedFile.toPath()));
                    String[] line = finInp.split("\n");
                    String shead = "";
                    for (String head : line) {
                        head = head.trim();
                        if (head.startsWith(">")) {
                            shead = head.substring(1); // remove '>'
                        }
                    }
                    header = shead;
                    finInp = finInp.replaceAll("(?m)^>.*$", "").trim();
                    // Show in text area
                    dnaBox.setText(finInp);
                    dnaBox.setForeground(Color.BLACK);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error reading file:\n" + ex.getMessage());
                }
            }
        }

        if(e.getSource()==btn[1]) {

            panels[3].setVisible(false);panels[4].setVisible(false);
            panels[5].setVisible(true);
            panels[3].setBounds(40,180,500,250);
            scroll1.setBounds(10,35,580,140); finInp=dnaBox.getText();
            if(finInp.equals(placeholder)){finInp="";} len = String.valueOf(finInp.length());
            txtb.setBounds(200,185,100,25); txtb.setText(len + " bp");
            txtb.setEditable(false); txtbb.setBounds(200,218,280,25); txtbb.setText(header);
            txtbb.setEditable(false);
            btn[2].setVisible(true);

            logic(posi);

            for (int i = 0; i < posi.length ; i++) {
                posi[i].setEditable(false);
            }
        }

        if (e.getSource() == btn[2]) {
            JFileChooser chooser = new JFileChooser();
            chooser.setDialogTitle("Save Panel as PDF");
            chooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("PDF Documents", "pdf"));

            int userSelection = chooser.showSaveDialog(null);
            if (userSelection == JFileChooser.APPROVE_OPTION) {
                File fileToSave = chooser.getSelectedFile();
                String filePath = fileToSave.getAbsolutePath();
                if (!filePath.toLowerCase().endsWith(".pdf")) {
                    filePath += ".pdf";
                }

                try {

                    BufferedImage panelImage = new BufferedImage(
                            panels[5].getWidth(),
                            panels[5].getHeight(),
                            BufferedImage.TYPE_INT_RGB
                    );
                    Graphics2D g2d = panelImage.createGraphics();
                    panels[5].paintAll(g2d);  // paint the panel into image
                    g2d.dispose();


                    ByteArrayOutputStream baos = new ByteArrayOutputStream();
                    ImageIO.write(panelImage, "png", baos);
                    baos.flush();
                    byte[] imageInBytes = baos.toByteArray();
                    baos.close();


                    PdfWriter writer = new PdfWriter(filePath);
                    PdfDocument pdfDoc = new PdfDocument(writer);
                    Document document = new Document(pdfDoc);

                    Image img = new Image(ImageDataFactory.create(imageInBytes));

                    float pageWidth = pdfDoc.getDefaultPageSize().getWidth()
                            - document.getLeftMargin() - document.getRightMargin();
                    float scale = pageWidth / img.getImageWidth(); // scale factor
                    img.scaleAbsolute(pageWidth, img.getImageHeight() * scale);

                    document.add(img);

                    document.close();

                    JOptionPane.showMessageDialog(null, "PDF saved successfully:\n" + filePath);

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error saving PDF:\n" + ex.getMessage());
                    ex.printStackTrace();
                }
            }
        }

        if(e.getSource()==btn[4]) {
            box1.setSelected(true);box2.setSelected(true);box3.setSelected(true);box4.setSelected(true);box5.setSelected(true);
            box6.setSelected(true);box7.setSelected(true);box8.setSelected(true);box9.setSelected(true);box10.setSelected(true);
            box11.setSelected(true);box12.setSelected(true);box13.setSelected(true);box14.setSelected(true);box15.setSelected(true);
        }

        if(e.getSource()==btn[3]) {
            dnaBox.setText(placeholder);dnaBox.setForeground(Color.GRAY);
            txtb.setText("0" + " bp"); txtbb.setText("");
            panels[3].setVisible(true);panels[4].setVisible(true);
            btn[2].setVisible(false);
            box1.setSelected(false);box2.setSelected(false);box3.setSelected(false);box4.setSelected(false);box5.setSelected(false);
            box6.setSelected(false);box7.setSelected(false);box8.setSelected(false);box9.setSelected(false);box10.setSelected(false);
            box11.setSelected(false); box12.setSelected(false);box13.setSelected(false);box14.setSelected(false);
            box15.setSelected(false);panels[5].setVisible(false); panels[3].setBounds(40,180,600,250);
            scroll1.setBounds(10,35,570,140);
        }
    }

    public void logic(JTextField[] posi){

        String dna = dnaBox.getText().toUpperCase().replaceAll("[^ATGC]","");

        String[] enzymes = { "GAATTC", "AAGCTT", "GGATCC", "CCGG", "GCTAGC", "TCGA", "GGCCGGCC", "CAGCTG", "AGCT",
                "GGTACC", "GCGGCCGC", "AGATCT", "CCCGGG", "GGCC", "ACCTGC" };


        JCheckBox[] boxes = { box1, box2, box3, box4, box5, box6, box7, box8, box9, box10, box11, box12, box13, box14, box15 };

        int[] cutIndex = { 1, 1, 1, 1, 5, 4, 4, 3, 2, 5, 2, 1, 3, 2, 4 };

        for (int i = 0; i < enzymes.length; i++) {
            if (boxes[i].isSelected()) {
                String dnaSeq = dna;
                String site = enzymes[i];
                int index = dnaSeq.indexOf(site);
                int count = 0;
                String pos = "";

                while (index != -1) {
                    count++;
                    pos += (index + cutIndex[i] + 1) + ", ";
                    index = dnaSeq.indexOf(site, index + 1);
                }
                if (count == 0) {
                    posi[i].setText("-");
                }
                else {
                    posi[i].setFont(new Font("Arial", Font.BOLD, 11));
                    posi[i].setText(count + " : [" + pos.substring(0, pos.length() - 2) + "]");
                }
            }
            else {
                posi[i].setText("-");
            }
        }

    }
}