import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;
import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.Point;
import java.util.ArrayList;
import java.awt.Font;
import java.awt.Color;

class DrawPanel extends JPanel implements MouseListener {

    private Deck d;
    private Card[][] cards;

    private ArrayList<Card> cardSelected;

    private Rectangle replaceingButton;
    private Rectangle resetingButton;

    public DrawPanel() {

        cards = new Card[3][3];
        d = new Deck();

        cardSelected = new ArrayList<Card>();

        replaceingButton = new Rectangle(50, 420, 150, 40);
        resetingButton = new Rectangle(220, 420, 150, 40);

        for (int r = 0; r < cards.length; r++) {
            for (int c = 0; c < cards.length; c++) {
                cards[r][c] = d.getRandomCard();
            }
        }

        this.addMouseListener(this);
    }

    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        g.setColor(new Color(0, 120, 0));
        g.fillRect(0, 0, getWidth(), getHeight());

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Elevens", 185, 30);

        int x = 50;
        int y = 50;

        for (int r = 0; r < cards.length; r++) {
            for (int c = 0; c < cards.length; c++) {

                g.drawImage(cards[r][c].getImage(), x, y, null);

                Rectangle cardHitBox =
                        new Rectangle(x, y,
                                cards[r][c].getImage().getWidth(),
                                cards[r][c].getImage().getHeight());

                cards[r][c].setHitbox(cardHitBox);

                if (cards[r][c].getHighlight()) {

                    g.setColor(Color.RED);

                    g.drawRect(x, y,
                            (int) cardHitBox.getWidth(),
                            (int) cardHitBox.getHeight());

                    g.drawRect(x + 1, y + 1,
                            (int) cardHitBox.getWidth() - 2,
                            (int) cardHitBox.getHeight() - 2);

                    g.setColor(Color.WHITE);
                }

                x += 80;
            }

            y += 100;
            x = 50;
        }

        g.setFont(new Font("Arial", Font.BOLD, 16));
        g.setColor(Color.WHITE);
        g.drawString("Cards Left: " + d.getDeck().size(), 50, 375);

        g.setFont(new Font("Arial", Font.PLAIN, 12));
        g.drawString("Right click cards to select them", 50, 395);
        g.drawString("Select cards and press Replace Cards", 50, 410);

        g.setColor(new Color(220, 220, 220));

        g.fillRect(replaceingButton.x, replaceingButton.y,
                replaceingButton.width, replaceingButton.height);

        g.fillRect(resetingButton.x, resetingButton.y,
                resetingButton.width, resetingButton.height);

        g.setColor(Color.BLACK);

        g.drawRect(replaceingButton.x, replaceingButton.y,
                replaceingButton.width, replaceingButton.height);

        g.drawRect(resetingButton.x, resetingButton.y,
                resetingButton.width, resetingButton.height);

        g.setFont(new Font("Arial", Font.BOLD, 14));

        g.drawString("Replace Cards",
                replaceingButton.x + 20,
                replaceingButton.y + 25);

        g.drawString("Reset Game",
                resetingButton.x + 35,
                resetingButton.y + 25);
    }

    public int valueChecker(Card c) {

        String v = c.getValue();

        if (v.equals("A")) {
            return 1;
        }

        if (v.equals("J") || v.equals("Q") || v.equals("K")) {
            return 0;
        }

        return Integer.parseInt(v);
    }

    public boolean elevenChecker() {

        if (cardSelected.size() != 2) {
            return false;
        }

        int sum = 0;

        for (Card c : cardSelected) {
            sum += valueChecker(c);
        }

        return sum == 11;
    }

    public boolean faceChecker() {

        if (cardSelected.size() != 3) {
            return false;
        }

        boolean j = false;
        boolean q = false;
        boolean k = false;

        for (Card c : cardSelected) {

            String v = c.getValue();

            if (v.equals("J")) {
                j = true;
            }

            if (v.equals("Q")) {
                q = true;
            }

            if (v.equals("K")) {
                k = true;
            }
        }

        return j && q && k;
    }

    public void buttonMethod() {

        if (elevenChecker() || faceChecker()) {

            for (int r = 0; r < cards.length; r++) {
                for (int c = 0; c < cards.length; c++) {

                    if (cardSelected.contains(cards[r][c])) {

                        if (d.getDeck().size() != 0) {
                            cards[r][c] = d.getRandomCard();
                        }
                    }
                }
            }
        }

        for (Card c : cardSelected) {

            if (c.getHighlight()) {
                c.flipHighlight();
            }
        }

        cardSelected.clear();
    }

    public void resetGame() {

        d = new Deck();

        cardSelected.clear();

        for (int r = 0; r < cards.length; r++) {
            for (int c = 0; c < cards.length; c++) {
                cards[r][c] = d.getRandomCard();
            }
        }
    }
    public void mousePressed(MouseEvent e) {
        Point p = e.getPoint();
        int button = e.getButton();
        if (replaceingButton.contains(p)) {
            buttonMethod();
        }
        if (resetingButton.contains(p)) {
            resetGame();
        }
        for (int r = 0; r < cards.length; r++) {
            for (int c = 0; c < cards.length; c++) {
                if (d.getDeck().size() != 0 && button == 1) {
                    if (cards[r][c].getHitbox().contains(p)) {
                        cards[r][c] = d.getRandomCard();
                    }
                }
                if (button == 3 && cards[r][c].getHitbox().contains(p)) {
                    cards[r][c].flipHighlight();
                    if (cardSelected.contains(cards[r][c])) {
                        cardSelected.remove(cards[r][c]);
                    }
                    else {
                        if (cardSelected.size() < 3) {
                            cardSelected.add(cards[r][c]);
                        }
                    }
                }
            }
        }
    }
    public void mouseReleased(MouseEvent e) { }

    public void mouseEntered(MouseEvent e) { }

    public void mouseExited(MouseEvent e) { }

    public void mouseClicked(MouseEvent e) { }
}