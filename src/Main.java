import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.AffineTransform;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class Main extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField degree_field;
    private JTextField slope_field;
    private DrawingPanel drawingPanel; 

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Main frame = new Main();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public Main() {
        setTitle("Mercury Slope Analyzer");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(50, 50, 1100, 650); 
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);
        
        JLabel degree_label = new JLabel("Angle (Deg): ");
        degree_label.setHorizontalAlignment(SwingConstants.RIGHT);
        degree_label.setBounds(10, 30, 85, 30);
        contentPane.add(degree_label);
        
        degree_field = new JTextField();
        degree_field.setBounds(105, 31, 60, 30);
        contentPane.add(degree_field);
        degree_field.setColumns(10);
        
        JLabel lblNewLabel_1 = new JLabel("---------------------->");
        lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
        lblNewLabel_1.setBounds(175, 30, 104, 30);
        contentPane.add(lblNewLabel_1);
        
        JLabel slope_label = new JLabel("Slope (%): ");
        slope_label.setHorizontalAlignment(SwingConstants.RIGHT);
        slope_label.setBounds(275, 30, 71, 30);
        contentPane.add(slope_label);
        
        JLabel slope_num_label = new JLabel("");
        slope_num_label.setHorizontalAlignment(SwingConstants.LEFT);
        slope_num_label.setBounds(349, 30, 60, 30);
        contentPane.add(slope_num_label);
        
        JLabel slope_label_1 = new JLabel("Slope: (%)");
        slope_label_1.setHorizontalAlignment(SwingConstants.RIGHT);
        slope_label_1.setBounds(24, 80, 71, 30);
        contentPane.add(slope_label_1);
        
        slope_field = new JTextField();
        slope_field.setColumns(10);
        slope_field.setBounds(105, 80, 60, 30);
        contentPane.add(slope_field);
        
        JLabel lblNewLabel_1_1 = new JLabel("---------------------->");
        lblNewLabel_1_1.setHorizontalAlignment(SwingConstants.CENTER);
        lblNewLabel_1_1.setBounds(175, 80, 104, 30);
        contentPane.add(lblNewLabel_1_1);
        
        JLabel degree_label_2 = new JLabel("Angle(Deg): ");
        degree_label_2.setHorizontalAlignment(SwingConstants.RIGHT);
        degree_label_2.setBounds(275, 80, 71, 30);
        contentPane.add(degree_label_2);
        
        JLabel degree_num_label_1 = new JLabel("");
        degree_num_label_1.setHorizontalAlignment(SwingConstants.LEFT);
        degree_num_label_1.setBounds(349, 80, 60, 30);
        contentPane.add(degree_num_label_1);
        
        JLabel Hyp_label = new JLabel("");
        Hyp_label.setHorizontalAlignment(SwingConstants.LEFT);
        Hyp_label.setBounds(450, 45, 300, 30);
        Hyp_label.setFont(new Font("Tahoma", Font.BOLD, 12));
        Hyp_label.setForeground(Color.BLUE);
        contentPane.add(Hyp_label);
        
        JLabel TotalHyp_label = new JLabel("");
        TotalHyp_label.setHorizontalAlignment(SwingConstants.LEFT);
        TotalHyp_label.setBounds(450, 75, 350, 30);
        TotalHyp_label.setFont(new Font("Tahoma", Font.BOLD, 12));
        TotalHyp_label.setForeground(new Color(0, 100, 0));
        contentPane.add(TotalHyp_label);
        
        drawingPanel = new DrawingPanel();
        drawingPanel.setBounds(25, 130, 1030, 320); 
        drawingPanel.setBackground(Color.WHITE);
        drawingPanel.setBorder(javax.swing.BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        contentPane.add(drawingPanel);
        
        JButton calculate_btn = new JButton("Calculate");
        calculate_btn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String degree_text = degree_field.getText().trim();
                    String slope_text = slope_field.getText().trim();
                    
                    double finalDegree = 0;
                    
                    //If the degree is known
                    if(!degree_text.isEmpty() && slope_text.isEmpty()) {
                        double degree = Double.parseDouble(degree_text);
                        if(degree < 0.0 || degree > 45.0) {
                            JOptionPane.showMessageDialog(null, "Please enter an angle between 0-45 degrees.", "Error!", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                        
                        double slope_1 = Math.tan(Math.toRadians(degree))*100;
                        double rad = Math.toRadians(degree);
                        double c = 50.0 / Math.cos(rad); 
                        double c_total = 1000.0 / Math.cos(rad);
                        
                        slope_num_label.setText(String.format("%.2f", slope_1));
                        slope_field.setEditable(false);
                        
                        Hyp_label.setText("Rafter Length (50cm): " + String.format("%.2f cm", c));
                        TotalHyp_label.setText("Total Rafter Length (10m): " + String.format("%.2f cm", c_total));
                        
                        degree_field.setEditable(false);
                        
                        finalDegree = degree;
                    }
                    //If slope is known
                    else if(degree_text.isEmpty() && !slope_text.isEmpty()) {
                        double slope = Double.parseDouble(slope_text); 
                        double degree = Math.toDegrees(Math.atan(slope/100.0));
                        double rad = Math.toRadians(degree);
                        double c = 50.0 / Math.cos(rad);
                        double c_total = 1000.0 / Math.cos(rad);
                        
                        degree_num_label_1.setText(String.format("%.2f", degree));
                        degree_field.setEditable(false);
                        slope_field.setEditable(false);
                        
                        Hyp_label.setText("Rafter Length (50cm): " + String.format("%.2f cm", c));
                        TotalHyp_label.setText("Total Rafter Length (10m): " + String.format("%.2f cm", c_total));
                        
                        finalDegree = degree;
                    }
                    else {
                        JOptionPane.showMessageDialog(null, "Please fill only one field to calculate.", "Error!", JOptionPane.ERROR_MESSAGE);
                        return;
                    }      
                    drawingPanel.setAngle(finalDegree);
                    
                } catch(Exception e1){
                    JOptionPane.showMessageDialog(null, "Invalid input. Please enter numbers only.", "Error!", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        calculate_btn.setBounds(327, 470, 100, 30);
        contentPane.add(calculate_btn);
        
        JButton clear_btn = new JButton("Clear");
        clear_btn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                degree_field.setText("");
                slope_field.setText("");
                slope_field.setEditable(true);
                degree_field.setEditable(true);
                slope_num_label.setText("");
                degree_num_label_1.setText("");
                Hyp_label.setText("");
                TotalHyp_label.setText("");
                
                drawingPanel.setAngle(0);
            }
        });
        clear_btn.setBounds(600, 470, 100, 30);
        contentPane.add(clear_btn);
    }
    
    class DrawingPanel extends JPanel {
        
        private double realAngle = 0.0;   
        private final double VISUAL_ANGLE = 12.0;   
        private final double STEP_CM = 50.0; 
        private final int SEGMENTS = 20;
        private final double TOTAL_BASE_CM = STEP_CM * SEGMENTS; 

        public void setAngle(double angle) {
            this.realAngle = angle;
            repaint(); 
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            
            if (realAngle <= 0.001) {
                g.drawString("Analysis chart will appear here after calculation.", 50, 150);
                return;
            }

            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

            int width = getWidth();
            int height = getHeight();

            int marginX = 80;   
            int marginBottom = 40;

            int drawWidth = width - (2 * marginX);
            int startX = marginX;
            int startY = height - marginBottom; 

            double pixelsPerCM = drawWidth / TOTAL_BASE_CM;

            double realRadian = Math.toRadians(realAngle);
            double visualRadian = Math.toRadians(VISUAL_ANGLE); 
            
            g2d.setColor(Color.BLACK);
            g2d.setStroke(new BasicStroke(3));
            g2d.drawLine(startX, startY, startX + drawWidth, startY);
            g2d.setFont(new Font("Arial", Font.BOLD, 12));
            g2d.drawString("0", startX - 5, startY + 20);

            g2d.setStroke(new BasicStroke(1)); 
            g2d.setFont(new Font("SansSerif", Font.PLAIN, 10));

            for (int i = 1; i <= SEGMENTS; i++) {
                double currentBaseCM = i * STEP_CM; 

                double realHeightCM = currentBaseCM * Math.tan(realRadian);
                double visualHeightCM = currentBaseCM * Math.tan(visualRadian);

                int xPos = startX + (int)(currentBaseCM * pixelsPerCM);
                int heightInPixels = (int)(visualHeightCM * pixelsPerCM);
                int yPosTop = startY - heightInPixels;

                g2d.setColor(new Color(200, 50, 50)); 
                g2d.drawLine(xPos, startY, xPos, yPosTop);

                double prevBaseCM = (i - 1) * STEP_CM;
                double prevVisualHeightCM = prevBaseCM * Math.tan(visualRadian);
                int xPrev = startX + (int)(prevBaseCM * pixelsPerCM);
                int yPrev = startY - (int)(prevVisualHeightCM * pixelsPerCM);
                
                g2d.setColor(Color.BLUE);
                g2d.setStroke(new BasicStroke(2));
                g2d.drawLine(xPrev, yPrev, xPos, yPosTop);
                g2d.setStroke(new BasicStroke(1)); 

                AffineTransform originalTransform = g2d.getTransform();

                g2d.setColor(Color.DARK_GRAY);
                g2d.translate(xPos, startY + 8); 
                g2d.rotate(Math.toRadians(90)); 
                g2d.drawString(String.format("%.0f", currentBaseCM), 0, 3);
                g2d.setTransform(originalTransform); 

                g2d.setColor(new Color(0, 100, 0)); 
                g2d.translate(xPos - 3, yPosTop + (heightInPixels / 2)); 
                g2d.rotate(Math.toRadians(-90)); 
                
                String heightText = String.format("%.1f", realHeightCM);
                g2d.drawString(heightText, -10, 0); 

                g2d.setTransform(originalTransform); 
            }
            
            g2d.setColor(Color.BLACK);
            g2d.setFont(new Font("Arial", Font.BOLD, 14));
            g2d.drawString("10 Meter Roof Analysis (50cm segments)", startX, 30);
            g2d.setFont(new Font("Arial", Font.PLAIN, 12));
            g2d.drawString("Angle: " + String.format("%.2f", realAngle) + "°", startX, 50);
        }
    }
}