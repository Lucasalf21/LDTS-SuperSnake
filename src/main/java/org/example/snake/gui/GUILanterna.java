package org.example.snake.gui;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.terminal.swing.AWTTerminalFontConfiguration;
import org.example.snake.model.Position;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.List;

public class GUILanterna implements GUI {

    public GUILanterna(Screen screen) {
        this.screen = screen;
    }

    public GUILanterna(int width, int height) throws IOException, URISyntaxException, FontFormatException {
        AWTTerminalFontConfiguration fontConfig = loadSquareFont();
        Terminal terminal = createTerminal(width, height, fontConfig);
        this.screen = createScreen(terminal);
    }
    private Screen screen;
    public ACTION getNextAction() throws IOException {
        KeyStroke keyStroke = screen.pollInput();
        if (keyStroke == null)
            return ACTION.NONE;
        if (keyStroke.getKeyType() == KeyType.EOF)
            return ACTION.QUIT;
        if (keyStroke.getKeyType() == KeyType.Character && keyStroke.getCharacter() == 'q')
            return ACTION.QUIT;
        if (keyStroke.getKeyType() == KeyType.ArrowUp)
            return ACTION.UP;
        if (keyStroke.getKeyType() == KeyType.ArrowRight)
            return ACTION.RIGHT;
        if (keyStroke.getKeyType() == KeyType.ArrowDown)
            return ACTION.DOWN;
        if (keyStroke.getKeyType() == KeyType.ArrowLeft)
            return ACTION.LEFT;
        if (keyStroke.getKeyType() == KeyType.Enter || keyStroke.getKeyType() == KeyType.Backspace)
            return ACTION.SELECT;
        return ACTION.NONE;
    }

    private void drawCharacter(int x, int y, char c, String color) {
        TextGraphics tg = screen.newTextGraphics();
        tg.setForegroundColor(TextColor.Factory.fromString(color));
        tg.putString(x, y + 1, "" + c);
    }
    public void drawSnake(List<Position> body){
        drawCharacter(body.get(0).getX(), body.get(0).getY(), '0', "#00FF00");
        int p = 1;
        while(p < body.size()) {
            drawCharacter(body.get(p).getX(), body.get(p).getY(), 'O', "#00FF00");
            p++;
        }
    }
    public void drawObstacle(Position position){
        drawCharacter(position.getX(), position.getY(),'#', "#93BFEB");
    }

    public void drawApple(Position position){
        drawCharacter(position.getX(), position.getY(),'A', "#8C2D19");
    }

    @Override
    public void drawPowerUp(Position position) {
        drawCharacter(position.getX(), position.getY(),'U', "#008870");
    }

    @Override
    public void drawPowerDown(Position position) {
        drawCharacter(position.getX(), position.getY(),'D', "#008870");
    }

    @Override
    public void drawText(Position position, String text, String color) {
        TextGraphics txt = screen.newTextGraphics();
        txt.setForegroundColor(TextColor.Factory.fromString(color));
        txt.putString(position.getX(), position.getY(), text);
    }

    @Override
    public void drawScore(int score) {
        drawText(new Position(0, 22), "Score: " + score, "#FFFFFF");
    }

    @Override
    public void clear() {
        screen.clear();
    }

    @Override
    public void refresh() throws IOException {
        screen.refresh();
    }

    @Override
    public void close() throws IOException {
        screen.close();
    }

    private Screen createScreen(Terminal terminal) throws IOException {
        final Screen screen;
        screen = new TerminalScreen(terminal);

        screen.setCursorPosition(null);
        screen.startScreen();
        screen.doResizeIfNecessary();
        return screen;
    }

    private Terminal createTerminal(int width, int height, AWTTerminalFontConfiguration fontConfig) throws IOException {
        TerminalSize terminalSize = new TerminalSize(width, height + 1);
        DefaultTerminalFactory terminalFactory = new DefaultTerminalFactory()
                .setInitialTerminalSize(terminalSize);
        terminalFactory.setForceAWTOverSwing(true);
        terminalFactory.setTerminalEmulatorFontConfiguration(fontConfig);
        Terminal terminal = terminalFactory.createTerminal();
        return terminal;
    }

    private AWTTerminalFontConfiguration loadSquareFont() throws URISyntaxException, FontFormatException, IOException {
        URL resource = getClass().getClassLoader().getResource("fonts/square.ttf");
        File fontFile = new File(resource.toURI());
        Font font = Font.createFont(Font.TRUETYPE_FONT, fontFile);

        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        ge.registerFont(font);

        Font loadedFont = font.deriveFont(Font.PLAIN, 25);
        AWTTerminalFontConfiguration fontConfig = AWTTerminalFontConfiguration.newInstance(loadedFont);
        return fontConfig;
    }
}