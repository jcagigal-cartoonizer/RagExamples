package com.cartoonizer.rag.openai;

import com.cartoonizer.rag.ollama.OllamaWithRetrievalAugmentor;
import static com.cartoonizer.rag.ollama.OllamaWithRetrievalAugmentor.OLLAMA_MODEL;
import static com.cartoonizer.rag.openai.OpenAiChatWithAugmentorGeneric.FOLDERS;
import static com.cartoonizer.rag.openai.OpenAiChatWithAugmentorGeneric.NO_DOCUMENTS;
import static com.cartoonizer.rag.openai.OpenAiChatWithAugmentorGeneric.URLS;
import static com.cartoonizer.rag.openai.OpenAiChatWithAugmentorGeneric.USE_ANTHROPIC;
import static com.cartoonizer.rag.openai.OpenAiChatWithAugmentorGeneric.USE_OLLAMA;
import static com.cartoonizer.rag.utils.ApiKeys.CLAUDE_API_KEY;
import static com.cartoonizer.rag.utils.ApiKeys.OPENAI_API_KEY;
import static com.cartoonizer.rag.utils.ModelNames.CHAT_GPT_MINI;
import static com.cartoonizer.rag.utils.ModelNames.CLAUDE_HAIKU;
import com.cartoonizer.utils.Utils;
import dev.langchain4j.data.message.ChatMessage;
import static dev.langchain4j.data.message.ChatMessageType.USER;
import dev.langchain4j.data.message.UserMessage;
import java.io.File;
import java.util.List;
import javax.swing.JFileChooser;
import javax.swing.SwingUtilities;

/**
 *
 * @author cagi
 */
public class OpenAiChatApp extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(OpenAiChatApp.class.getName());
    public static final String SESSION_UUID = "281e974c-4fe0-45f9-be36-1979014d1261"; 
    /**
     * Creates new form OpenAiChatApp
     */
    public OpenAiChatApp() {
//        USE_OLLAMA = true;
//        USE_ANTHROPIC = true;
        initComponents();
    }
    private AiChatInterface chat;
    private AiChatInterface createChat() {
        AiChatInterface chat = null;
//        AiChatInterface chat = new OpenAiChatNoDocuments(ApiKeys.OPENAI_API_KEY, ModelNames.CHAT_GPT_MINI);
//        AiChatInterface chat = new RagWithGuardrails();
        String model = "";
        jLabelDocuments.setText(NO_DOCUMENTS ? "NOT USING DOCUMENTS" : "USING DOCUMENTS");
        if (USE_OLLAMA) {
            model = "OLLAMA";
            if (NO_DOCUMENTS) {
                chat = new OpenAiChatNoDocuments(OPENAI_API_KEY, OLLAMA_MODEL);
            } else {
                chat = new OllamaWithRetrievalAugmentor(OPENAI_API_KEY, OLLAMA_MODEL, FOLDERS, URLS);
            }
        } else if (USE_ANTHROPIC) {
            model = "CLAUDE";
            if (NO_DOCUMENTS) {
                chat = new OpenAiChatNoDocuments(CLAUDE_API_KEY, CLAUDE_HAIKU);
            } else {
                chat = new UpdateTableWithAi("database-rag-files", "", CLAUDE_API_KEY, CLAUDE_HAIKU);
            }
        } else {
            model = "OPENAI";
            if (NO_DOCUMENTS) {
                chat = new OpenAiChatNoDocuments(OPENAI_API_KEY, CHAT_GPT_MINI);
            } else {
                chat = new OpenAiChatWithAugmentorGeneric(OPENAI_API_KEY, CHAT_GPT_MINI, FOLDERS, URLS);
            }
        }
        jLabelModel.setText("Model: " + model);
        chat.init();
        System.out.println("OpenAiChatApp createChat after init() model = " + model);
        return chat;
    }
    public void setupOpenAi() {
        labelMessages.setText("Starting session...");
        btnStart.setEnabled(false);
        btnAskQuestion.setEnabled(false);
        btnSave.setEnabled(false);
        new Thread(){
            @Override
            public void run() {
                chat = createChat();
                SwingUtilities.invokeLater(new Runnable() {
                    public void run() {
                        labelMessages.setText("Session started");
                        btnAskQuestion.setEnabled(true);
                        btnSave.setEnabled(true);
                    }
                });
            }
            
        }.start();
    }
    public StringBuilder conversation;
    public void ask() {
        labelMessages.setText("Thinking...");
        if (conversation == null) {
            conversation = new StringBuilder();
        }
        textAreaAnswer.setText("");
        btnAskQuestion.setEnabled(false);
        btnSave.setEnabled(true);
        new Thread(){
            @Override
            public void run() {
                String question = textAreaQuestion.getText();
                String answer = chat.askQuestion(question);
                SwingUtilities.invokeLater(new Runnable() {
                    public void run() {
                        if (answer != null) {
                            if (!answer.isBlank()) {
                                conversation.append("QUESTION: ").append(question).append("\n");
                                conversation.append("ANSWER:\n").append(answer).append("\n");
                            }
                            textAreaAnswer.setText(answer);
                            btnAskQuestion.setEnabled(true);
                            btnSave.setEnabled(true);
                            labelMessages.setText("");
                        } else {
                            textAreaAnswer.setText("ERROR: answer is null");
                            btnSave.setEnabled(false);
                        }
                    }
                });
            }
            
        }.start();
    }
    public void save() {
        String answer = textAreaAnswer.getText();
        StringBuilder sb = new StringBuilder("\n\nQUESTION\n");
        sb.append(textAreaQuestion.getText()).append("\n\nANSWER\n").append(answer);
        saveFile(sb.toString());
    }
    public void saveConversation() {
        String answer = conversation.toString();
        saveFile(answer);
    }
    public void saveFile(String answer) {
        JFileChooser fileChooser = new JFileChooser("./files/answer-files");
        int userSelection = fileChooser.showSaveDialog(this); 
        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToSave = fileChooser.getSelectedFile();
            System.out.println("Save as file: " + fileToSave.getAbsolutePath());
            Utils.saveFile(fileToSave.getAbsolutePath(), answer);
        }
    }
    private void listChatHistory() {
        List<ChatMessage> messages = chat.listHistory();
        StringBuilder sb = new StringBuilder();
        if (messages.isEmpty()) {
            sb.append("There are no saved messages\n");
        } else {
            for (ChatMessage message : messages) {
                sb.append("[").append(message.type()).append("] ").append(message.toString()).append("\n");
            }
        }
        this.textAreaAnswer.setText(sb.toString());
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        textAreaAnswer = new javax.swing.JTextArea();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        textAreaQuestion = new javax.swing.JTextArea();
        btnStart = new javax.swing.JButton();
        btnAskQuestion = new javax.swing.JButton();
        btnSave = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        labelMessages = new javax.swing.JLabel();
        jButtonSaveConversation = new javax.swing.JButton();
        jLabelModel = new javax.swing.JLabel();
        jLabelDocuments = new javax.swing.JLabel();
        btnMessages = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Answer");

        textAreaAnswer.setColumns(20);
        textAreaAnswer.setRows(5);
        jScrollPane1.setViewportView(textAreaAnswer);

        jLabel2.setText("Enter the question");

        textAreaQuestion.setColumns(20);
        textAreaQuestion.setRows(5);
        jScrollPane2.setViewportView(textAreaQuestion);

        btnStart.setText("Start session");
        btnStart.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnStartActionPerformed(evt);
            }
        });

        btnAskQuestion.setText("Ask question");
        btnAskQuestion.setEnabled(false);
        btnAskQuestion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                askQuestion(evt);
            }
        });

        btnSave.setText("Save");
        btnSave.setEnabled(false);
        btnSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                save(evt);
            }
        });

        labelMessages.setBackground(new java.awt.Color(255, 255, 255));
        labelMessages.setText("Start session");
        labelMessages.setToolTipText("");

        jButtonSaveConversation.setText("Save conversation");
        jButtonSaveConversation.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonSaveConversationActionPerformed(evt);
            }
        });

        jLabelModel.setText(" ");

        jLabelDocuments.setText(" ");

        btnMessages.setText("Messages");
        btnMessages.setEnabled(false);
        btnMessages.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                listMessages(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(labelMessages, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 226, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 797, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnStart, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnAskQuestion, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnMessages, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(18, 18, 18)
                        .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButtonSaveConversation, javax.swing.GroupLayout.PREFERRED_SIZE, 227, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addGap(286, 286, 286)
                .addComponent(jLabelModel, javax.swing.GroupLayout.PREFERRED_SIZE, 248, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabelDocuments, javax.swing.GroupLayout.PREFERRED_SIZE, 248, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(16, 16, 16)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 226, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(793, Short.MAX_VALUE)))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 1023, Short.MAX_VALUE)
                    .addContainerGap()))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelModel)
                    .addComponent(jLabelDocuments))
                .addGap(284, 284, 284)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 261, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnStart)
                    .addComponent(btnAskQuestion)
                    .addComponent(btnSave)
                    .addComponent(jButtonSaveConversation)
                    .addComponent(btnMessages))
                .addGap(18, 18, 18)
                .addComponent(labelMessages)
                .addGap(50, 50, 50)
                .addComponent(jLabel3)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(16, 16, 16)
                    .addComponent(jLabel2)
                    .addContainerGap(728, Short.MAX_VALUE)))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(52, 52, 52)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 261, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(453, Short.MAX_VALUE)))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnStartActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnStartActionPerformed
        setupOpenAi();
    }//GEN-LAST:event_btnStartActionPerformed

    private void askQuestion(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_askQuestion
        ask();
    }//GEN-LAST:event_askQuestion

    private void save(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_save
        save();
    }//GEN-LAST:event_save

    private void jButtonSaveConversationActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonSaveConversationActionPerformed
        saveConversation();
    }//GEN-LAST:event_jButtonSaveConversationActionPerformed

    private void listMessages(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_listMessages
        listChatHistory();
    }//GEN-LAST:event_listMessages

    /**
     * @param args the command line arguments
     */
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
        java.awt.EventQueue.invokeLater(() -> new OpenAiChatApp().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAskQuestion;
    private javax.swing.JButton btnMessages;
    private javax.swing.JButton btnSave;
    private javax.swing.JButton btnStart;
    private javax.swing.JButton jButtonSaveConversation;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabelDocuments;
    private javax.swing.JLabel jLabelModel;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel labelMessages;
    private javax.swing.JTextArea textAreaAnswer;
    private javax.swing.JTextArea textAreaQuestion;
    // End of variables declaration//GEN-END:variables
}
