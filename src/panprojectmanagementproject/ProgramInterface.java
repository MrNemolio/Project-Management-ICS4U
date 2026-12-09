
package panprojectmanagementproject;

import javax.swing.JOptionPane;

public class ProgramInterface extends javax.swing.JFrame {
    
    //for quiz window
    private QuizWindow otherWindow;
    String lessons[];
    int currentLesson;
    Student s;
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ProgramInterface.class.getName());

    public ProgramInterface() {
        initComponents();
        currentLesson = 0;
        initStudent();
        initLessons();
        changeLesson();
    }
    public void initLessons(){
        lessons = new String[5];
        lessons[0] = "";
        lessons[1] = "";
    }
    public void initStudent(){
        String name = JOptionPane.showInputDialog("What is your name?");
        s = new Student(name);
    }
    
    public void changeLesson(){
        lessonTxtArea.setText(lessons[currentLesson]);
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        lessonTxtArea = new javax.swing.JTextArea();
        programTitleTxt = new javax.swing.JLabel();
        lessonTxt = new javax.swing.JLabel();
        slidePrevBtn = new javax.swing.JButton();
        slideNextBtn = new javax.swing.JButton();
        UserStatsTxt = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        quizResultsTxtArea = new javax.swing.JTextArea();
        usernameTxt = new javax.swing.JLabel();
        usernameTxtField = new javax.swing.JTextField();
        averageTxt = new javax.swing.JLabel();
        averageTxtField = new javax.swing.JTextField();
        highestMarkTxt = new javax.swing.JLabel();
        highestMarkTxtField = new javax.swing.JTextField();
        lowestMarkTxt = new javax.swing.JLabel();
        lowestMarkTxtField = new javax.swing.JTextField();
        quizResultsTxt = new javax.swing.JLabel();
        quizPrevBtn = new javax.swing.JButton();
        quizNextBtn = new javax.swing.JButton();
        takeQuizBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(204, 204, 255));

        lessonTxtArea.setColumns(20);
        lessonTxtArea.setRows(5);
        jScrollPane1.setViewportView(lessonTxtArea);

        programTitleTxt.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        programTitleTxt.setText("Unit 6 Study Guide");

        lessonTxt.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lessonTxt.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lessonTxt.setText("Lesson 1:");

        slidePrevBtn.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        slidePrevBtn.setText("Previous");
        slidePrevBtn.setToolTipText("");
        slidePrevBtn.addActionListener(this::slidePrevBtnActionPerformed);

        slideNextBtn.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        slideNextBtn.setText("Next");
        slideNextBtn.setToolTipText("");
        slideNextBtn.addActionListener(this::slideNextBtnActionPerformed);

        UserStatsTxt.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        UserStatsTxt.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        UserStatsTxt.setText("User Statistics:");

        quizResultsTxtArea.setColumns(20);
        quizResultsTxtArea.setRows(5);
        jScrollPane2.setViewportView(quizResultsTxtArea);

        usernameTxt.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        usernameTxt.setText("User's Name:");

        usernameTxtField.setEditable(false);

        averageTxt.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        averageTxt.setText("Average:");

        averageTxtField.setEditable(false);

        highestMarkTxt.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        highestMarkTxt.setText("Highest Mark:");

        highestMarkTxtField.setEditable(false);

        lowestMarkTxt.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lowestMarkTxt.setText("Lowest Mark:");

        lowestMarkTxtField.setEditable(false);

        quizResultsTxt.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        quizResultsTxt.setText("Quiz 1 Results:");

        quizPrevBtn.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        quizPrevBtn.setText("Previous");
        quizPrevBtn.setToolTipText("");

        quizNextBtn.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        quizNextBtn.setText("Next");
        quizNextBtn.setToolTipText("");

        takeQuizBtn.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        takeQuizBtn.setText("Take Quiz");
        takeQuizBtn.setToolTipText("");
        takeQuizBtn.addActionListener(this::takeQuizBtnActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 536, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(slidePrevBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 261, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(slideNextBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(lessonTxt)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(UserStatsTxt)
                        .addGap(184, 184, 184))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(44, 44, 44)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(takeQuizBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 410, Short.MAX_VALUE)
                            .addComponent(jScrollPane2)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addComponent(usernameTxt)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(usernameTxtField, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addComponent(averageTxt)
                                                .addGap(33, 33, 33)
                                                .addComponent(averageTxtField, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                                .addComponent(lowestMarkTxt)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED))
                                            .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addComponent(highestMarkTxt)
                                                .addGap(8, 8, 8)))
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                            .addComponent(highestMarkTxtField, javax.swing.GroupLayout.DEFAULT_SIZE, 110, Short.MAX_VALUE)
                                            .addComponent(lowestMarkTxtField)))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(quizResultsTxt)
                                        .addGap(26, 26, 26)
                                        .addComponent(quizPrevBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(quizNextBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(2, 2, 2)))
                        .addGap(0, 47, Short.MAX_VALUE))))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(341, 341, 341)
                .addComponent(programTitleTxt)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(13, Short.MAX_VALUE)
                .addComponent(programTitleTxt)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lessonTxt)
                    .addComponent(UserStatsTxt))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 488, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(usernameTxt)
                            .addComponent(usernameTxtField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(highestMarkTxt)
                            .addComponent(highestMarkTxtField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(averageTxt)
                            .addComponent(averageTxtField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lowestMarkTxt)
                            .addComponent(lowestMarkTxtField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(15, 15, 15)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(quizResultsTxt)
                            .addComponent(quizPrevBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(quizNextBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 396, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(slidePrevBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(slideNextBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(takeQuizBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void takeQuizBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_takeQuizBtnActionPerformed
        // check if second window has been created
        if(otherWindow == null) {
            otherWindow = new QuizWindow(this);
        }
        //set the other window to be visible
        otherWindow.setVisible(true);
        //hide this widnmow
        this.setVisible(false);
        
        
        
        
    }//GEN-LAST:event_takeQuizBtnActionPerformed

    private void slideNextBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_slideNextBtnActionPerformed
        if(currentLesson < 4){
            currentLesson += 1;
        }
        changeLesson();
    }//GEN-LAST:event_slideNextBtnActionPerformed

    private void slidePrevBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_slidePrevBtnActionPerformed
        if(currentLesson > 0){
            currentLesson -= 1;
        }
        changeLesson();
    }//GEN-LAST:event_slidePrevBtnActionPerformed

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new ProgramInterface().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel UserStatsTxt;
    private javax.swing.JLabel averageTxt;
    private javax.swing.JTextField averageTxtField;
    private javax.swing.JLabel highestMarkTxt;
    private javax.swing.JTextField highestMarkTxtField;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lessonTxt;
    private javax.swing.JTextArea lessonTxtArea;
    private javax.swing.JLabel lowestMarkTxt;
    private javax.swing.JTextField lowestMarkTxtField;
    private javax.swing.JLabel programTitleTxt;
    private javax.swing.JButton quizNextBtn;
    private javax.swing.JButton quizPrevBtn;
    private javax.swing.JLabel quizResultsTxt;
    private javax.swing.JTextArea quizResultsTxtArea;
    private javax.swing.JButton slideNextBtn;
    private javax.swing.JButton slidePrevBtn;
    private javax.swing.JButton takeQuizBtn;
    private javax.swing.JLabel usernameTxt;
    private javax.swing.JTextField usernameTxtField;
    // End of variables declaration//GEN-END:variables
}
