import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.AffineTransform;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

public class VoidHarvester extends JPanel implements ActionListener, KeyListener, MouseMotionListener, MouseListener {

    // Configuración de pantalla
    static final int WIDTH = 1024;
    static final int HEIGHT = 720;

    // Estados del juego
    enum State { MENU, PLAYING, LEVEL_UP, GAME_OVER }
    State state = State.MENU;

    // Bucle de juego (60 FPS)
    Timer timer;
    Random rand = new Random();
    long frames = 0;

    // Controles
    boolean[] keys = new boolean[256];
    int mouseX = WIDTH / 2, mouseY = HEIGHT / 2;
    boolean mouseDown = false;

    // Jugador
    double px = WIDTH / 2.0, py = HEIGHT / 2.0;
    double pvx = 0, pvy = 0;
    double pAngle = 0;
    int hp = 100, maxHp = 100;
    int xp = 0, xpToNext = 50, level = 1;
    int score = 0, highScore = 0;
    double multiplier = 1.0;
    int comboTimer = 0;

    // Stats mejorables (Roguelite)
    double moveSpeed = 0.65;
    double fireRate = 10; // frames entre disparos
    double fireCooldown = 0;
    int bulletDamage = 25;
    int multiShot = 1;
    double dashCooldown = 0;
    int dashActive = 0;

    // Efectos de "Juice" (retroalimentación visual)
    int screenShake = 0;
    int hitFlash = 0;

    // Entidades
    List<Bullet> bullets = new ArrayList<>();
    List<Enemy> enemies = new ArrayList<>();
    List<Gem> gems = new ArrayList<>();
    List<Particle> particles = new ArrayList<>();
    List<Star> stars = new ArrayList<>();

    // Opciones de subida de nivel
    String[] upgradeNames = new String[3];
    int[] upgradeIds = new int[3];

    public VoidHarvester() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(new Color(8, 10, 18));
        setFocusable(true);
        addKeyListener(this);
        addMouseMotionListener(this);
        addMouseListener(this);

        // Fondo de estrellas
        for (int i = 0; i < 120; i++) {
            stars.add(new Star(rand.nextInt(WIDTH), rand.nextInt(HEIGHT), rand.nextDouble() * 2 + 0.5));
        }

        timer = new Timer(16, this);
        timer.start();
    }

    void startGame() {
        px = WIDTH / 2.0; py = HEIGHT / 2.0;
        pvx = 0; pvy = 0;
        hp = 100; maxHp = 100;
        xp = 0; xpToNext = 40; level = 1;
        score = 0; multiplier = 1.0; comboTimer = 0;
        moveSpeed = 0.65; fireRate = 10; bulletDamage = 25; multiShot = 1;
        dashCooldown = 0; dashActive = 0;
        bullets.clear(); enemies.clear(); gems.clear(); particles.clear();
        frames = 0;
        state = State.PLAYING;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (state == State.PLAYING) {
            updateGame();
        } else {
            // Animar estrellas en menús
            for (Star s : stars) s.update(0.2);
        }
        repaint();
    }

    void updateGame() {
        frames++;
        if (screenShake > 0) screenShake--;
        if (hitFlash > 0) hitFlash--;
        if (dashCooldown > 0) dashCooldown--;
        if (dashActive > 0) dashActive--;

        if (comboTimer > 0) {
            comboTimer--;
            if (comboTimer == 0) multiplier = Math.max(1.0, multiplier - 0.5);
        }

        // Movimiento del jugador con inercia
        double ax = 0, ay = 0;
        if (keys[KeyEvent.VK_W] || keys[KeyEvent.VK_UP]) ay -= 1;
        if (keys[KeyEvent.VK_S] || keys[KeyEvent.VK_DOWN]) ay += 1;
        if (keys[KeyEvent.VK_A] || keys[KeyEvent.VK_LEFT]) ax -= 1;
        if (keys[KeyEvent.VK_D] || keys[KeyEvent.VK_RIGHT]) ax += 1;

        if (ax != 0 || ay != 0) {
            double len = Math.hypot(ax, ay);
            pvx += (ax / len) * moveSpeed;
            pvy += (ay / len) * moveSpeed;
        }

        // Dash con Espacio
        if (keys[KeyEvent.VK_SPACE] && dashCooldown <= 0 && (ax != 0 || ay != 0)) {
            double len = Math.hypot(ax, ay);
            pvx = (ax / len) * 16;
            pvy = (ay / len) * 16;
            dashActive = 12;
            dashCooldown = 60;
            screenShake = 4;
            spawnExplosion(px, py, new Color(0, 240, 255), 12);
        }

        pvx *= 0.88;
        pvy *= 0.88;
        px = Math.max(20, Math.min(WIDTH - 20, px + pvx));
        py = Math.max(20, Math.min(HEIGHT - 20, py + pvy));

        pAngle = Math.atan2(mouseY - py, mouseX - px);

        // Estrellas con ligero paralaje
        for (Star s : stars) s.update(0.5);

        // Disparo
        if (fireCooldown > 0) fireCooldown--;
        if (mouseDown && fireCooldown <= 0) {
            fireCooldown = fireRate;
            double spread = 0.14;
            for (int i = 0; i < multiShot; i++) {
                double offset = (i - (multiShot - 1) / 2.0) * spread;
                double a = pAngle + offset;
                bullets.add(new Bullet(px + Math.cos(a) * 18, py + Math.sin(a) * 18,
                        Math.cos(a) * 14, Math.sin(a) * 14, bulletDamage));
            }
            // Retroceso sutil
            pvx -= Math.cos(pAngle) * 0.4;
            pvy -= Math.sin(pAngle) * 0.4;
        }

        // Generador dinámico de enemigos (escala con el tiempo)
        int spawnRate = Math.max(18, 65 - (int)(frames / 240));
        if (frames % spawnRate == 0) {
            spawnEnemy();
        }

        // Actualizar balas
        Iterator<Bullet> bIt = bullets.iterator();
        while (bIt.hasNext()) {
            Bullet b = bIt.next();
            b.x += b.vx;
            b.y += b.vy;
            b.life--;
            if (b.life <= 0 || b.x < 0 || b.x > WIDTH || b.y < 0 || b.y > HEIGHT) {
                bIt.remove();
            }
        }

        // Actualizar enemigos
        Iterator<Enemy> eIt = enemies.iterator();
        while (eIt.hasNext()) {
            Enemy en = eIt.next();
            double angle = Math.atan2(py - en.y, px - en.x);
            en.x += Math.cos(angle) * en.speed;
            en.y += Math.sin(angle) * en.speed;
            en.angle += en.rotSpeed;

            // Colisión bala -> enemigo
            Iterator<Bullet> bIt2 = bullets.iterator();
            while (bIt2.hasNext()) {
                Bullet b = bIt2.next();
                if (Math.hypot(b.x - en.x, b.y - en.y) < en.radius + 5) {
                    en.hp -= b.damage;
                    en.flash = 4;
                    bIt2.remove();
                    spawnExplosion(b.x, b.y, Color.WHITE, 4);
                    if (en.hp <= 0) break;
                }
            }

            if (en.flash > 0) en.flash--;

            if (en.hp <= 0) {
                // Muerte del enemigo
                score += (int)(en.scoreVal * multiplier);
                if (score > highScore) highScore = score;
                multiplier = Math.min(8.0, multiplier + 0.1);
                comboTimer = 150;
                screenShake = Math.max(screenShake, en.type == 2 ? 10 : 5);
                spawnExplosion(en.x, en.y, en.color, en.type == 2 ? 24 : 14);
                gems.add(new Gem(en.x, en.y, en.xpVal));
                eIt.remove();
                continue;
            }

            // Colisión enemigo -> jugador
            if (dashActive <= 0 && Math.hypot(px - en.x, py - en.y) < en.radius + 14) {
                hp -= en.damage;
                hitFlash = 10;
                screenShake = 12;
                spawnExplosion(px, py, new Color(255, 60, 80), 16);
                // Empujar enemigo
                en.x -= Math.cos(angle) * 40;
                en.y -= Math.sin(angle) * 40;
                if (hp <= 0) {
                    hp = 0;
                    state = State.GAME_OVER;
                }
            }
        }

        // Actualizar gemas de XP (imán hacia el jugador)
        Iterator<Gem> gIt = gems.iterator();
        while (gIt.hasNext()) {
            Gem g = gIt.next();
            double d = Math.hypot(px - g.x, py - g.y);
            if (d < 130) {
                g.x += (px - g.x) / d * 8.5;
                g.y += (py - g.y) / d * 8.5;
            }
            if (d < 20) {
                xp += g.val;
                gIt.remove();
                if (xp >= xpToNext) {
                    triggerLevelUp();
                }
            }
        }

        // Actualizar partículas
        Iterator<Particle> pIt = particles.iterator();
        while (pIt.hasNext()) {
            Particle p = pIt.next();
            p.x += p.vx;
            p.y += p.vy;
            p.vx *= 0.94;
            p.vy *= 0.94;
            p.life--;
            if (p.life <= 0) pIt.remove();
        }
    }

    void spawnEnemy() {
        double x, y;
        int side = rand.nextInt(4);
        if (side == 0) { x = rand.nextInt(WIDTH); y = -30; }
        else if (side == 1) { x = WIDTH + 30; y = rand.nextInt(HEIGHT); }
        else if (side == 2) { x = rand.nextInt(WIDTH); y = HEIGHT + 30; }
        else { x = -30; y = rand.nextInt(HEIGHT); }

        int r = rand.nextInt(100);
        if (r < 60) {
            // Dron rápido
            enemies.add(new Enemy(x, y, 0, 14, 30 + level * 5, 2.2 + level * 0.12, 12, 10, 100, new Color(255, 75, 110)));
        } else if (r < 90) {
            // Cazador ágil
            enemies.add(new Enemy(x, y, 1, 18, 50 + level * 8, 3.0 + level * 0.1, 15, 15, 180, new Color(255, 175, 40)));
        } else {
            // Destructor pesado
            enemies.add(new Enemy(x, y, 2, 28, 130 + level * 20, 1.3 + level * 0.08, 25, 35, 400, new Color(180, 70, 255)));
        }
    }

    void spawnExplosion(double x, double y, Color c, int count) {
        for (int i = 0; i < count; i++) {
            double a = rand.nextDouble() * Math.PI * 2;
            double sp = rand.nextDouble() * 5 + 1.5;
            particles.add(new Particle(x, y, Math.cos(a) * sp, Math.sin(a) * sp, c, 20 + rand.nextInt(20)));
        }
    }

    void triggerLevelUp() {
        xp -= xpToNext;
        level++;
        xpToNext = (int)(xpToNext * 1.35);
        state = State.LEVEL_UP;

        String[] allNames = {
                "CAÑÓN DOBLE (+1 Proyectil)",
                "CADENCIA EXTREMA (+25% Velocidad)",
                "PROYECTILES PLASMA (+15 Daño)",
                "PROPULSORES (+15% Velocidad)",
                "CASCO REFORZADO (+30 HP Máx y Cura)"
        };
        List<Integer> pool = new ArrayList<>();
        for (int i = 0; i < allNames.length; i++) pool.add(i);
        for (int i = 0; i < 3; i++) {
            int idx = pool.remove(rand.nextInt(pool.size()));
            upgradeIds[i] = idx;
            upgradeNames[i] = allNames[idx];
        }
    }

    void applyUpgrade(int slot) {
        int id = upgradeIds[slot];
        switch (id) {
            case 0: multiShot = Math.min(7, multiShot + 1); break;
            case 1: fireRate = Math.max(3, fireRate * 0.78); break;
            case 2: bulletDamage += 15; break;
            case 3: moveSpeed *= 1.15; break;
            case 4: maxHp += 30; hp = Math.min(maxHp, hp + 50); break;
        }
        state = State.PLAYING;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Aplicar screen shake
        if (screenShake > 0) {
            int sx = rand.nextInt(screenShake * 2) - screenShake;
            int sy = rand.nextInt(screenShake * 2) - screenShake;
            g2.translate(sx, sy);
        }

        // Estrellas
        g2.setColor(new Color(180, 210, 255, 140));
        for (Star s : stars) {
            g2.fillOval((int)s.x, (int)s.y, (int)s.size, (int)s.size);
        }

        // Gemas
        for (Gem gm : gems) {
            g2.setColor(new Color(0, 255, 170));
            g2.fillPolygon(
                    new int[]{(int)gm.x, (int)gm.x + 6, (int)gm.x, (int)gm.x - 6},
                    new int[]{(int)gm.y - 7, (int)gm.y, (int)gm.y + 7, (int)gm.y}, 4);
        }

        // Partículas
        for (Particle p : particles) {
            float alpha = Math.max(0, Math.min(1, p.life / 40f));
            g2.setColor(new Color(p.color.getRed(), p.color.getGreen(), p.color.getBlue(), (int)(alpha * 255)));
            g2.fillOval((int)p.x - 2, (int)p.y - 2, 5, 5);
        }

        // Balas
        g2.setColor(new Color(0, 240, 255));
        for (Bullet b : bullets) {
            g2.fillOval((int)b.x - 4, (int)b.y - 4, 8, 8);
        }

        // Enemigos
        for (Enemy en : enemies) {
            AffineTransform old = g2.getTransform();
            g2.translate(en.x, en.y);
            g2.rotate(en.angle);
            g2.setColor(en.flash > 0 ? Color.WHITE : en.color);
            if (en.type == 0) {
                g2.fillRect(-en.radius, -en.radius, en.radius * 2, en.radius * 2);
            } else if (en.type == 1) {
                g2.fillPolygon(new int[]{en.radius, -en.radius, -en.radius}, new int[]{0, -en.radius, en.radius}, 3);
            } else {
                g2.drawOval(-en.radius, -en.radius, en.radius * 2, en.radius * 2);
                g2.fillRect(-en.radius / 2, -en.radius / 2, en.radius, en.radius);
            }
            g2.setTransform(old);
        }

        // Jugador
        if (state != State.MENU) {
            AffineTransform old = g2.getTransform();
            g2.translate(px, py);
            g2.rotate(pAngle);
            g2.setColor(dashActive > 0 ? new Color(180, 255, 255) : new Color(0, 220, 255));
            g2.fillPolygon(new int[]{20, -14, -8, -14}, new int[]{0, -13, 0, 13}, 4);
            g2.setTransform(old);
        }

        // Destello rojo de daño
        if (hitFlash > 0) {
            g2.setColor(new Color(255, 0, 50, hitFlash * 12));
            g2.fillRect(0, 0, WIDTH, HEIGHT);
        }

        // HUD
        if (state == State.PLAYING || state == State.LEVEL_UP) {
            drawHUD(g2);
        }

        // Pantallas superpuestas
        if (state == State.MENU) {
            drawOverlay(g2, "VOID HARVESTER", "WASD: Mover  |  Ratón: Apuntar y Disparar  |  ESPACIO: Dash", "PULSA ENTER PARA DESPEGAR");
        } else if (state == State.GAME_OVER) {
            drawOverlay(g2, "NAVE DESTRUIDA", "Puntuación: " + score + "   |   Récord: " + highScore, "PULSA ENTER PARA REINTENTAR");
        } else if (state == State.LEVEL_UP) {
            drawLevelUp(g2);
        }
    }

    void drawHUD(Graphics2D g2) {
        // Barra de vida
        g2.setColor(new Color(30, 35, 50));
        g2.fillRect(20, 20, 220, 18);
        g2.setColor(new Color(255, 65, 95));
        g2.fillRect(20, 20, (int)(220.0 * hp / maxHp), 18);
        g2.setColor(Color.WHITE);
        g2.drawRect(20, 20, 220, 18);
        g2.setFont(new Font("Monospaced", Font.BOLD, 12));
        g2.drawString("HP " + hp + "/" + maxHp, 28, 34);

        // Barra de XP
        g2.setColor(new Color(30, 35, 50));
        g2.fillRect(20, 44, 220, 10);
        g2.setColor(new Color(0, 255, 170));
        g2.fillRect(20, 44, (int)(220.0 * xp / xpToNext), 10);

        // Puntuación y multiplicador
        g2.setFont(new Font("Monospaced", Font.BOLD, 22));
        g2.setColor(Color.WHITE);
        g2.drawString("SCORE: " + score, WIDTH - 260, 38);
        g2.setColor(new Color(255, 220, 50));
        g2.setFont(new Font("Monospaced", Font.BOLD, 16));
        g2.drawString(String.format("NIVEL %d  |  x%.1f", level, multiplier), WIDTH - 260, 60);
    }

    void drawOverlay(Graphics2D g2, String title, String sub, String action) {
        g2.setColor(new Color(5, 7, 15, 200));
        g2.fillRect(0, 0, WIDTH, HEIGHT);
        g2.setColor(new Color(0, 230, 255));
        g2.setFont(new Font("Monospaced", Font.BOLD, 54));
        drawCentered(g2, title, HEIGHT / 2 - 40);
        g2.setColor(Color.LIGHT_GRAY);
        g2.setFont(new Font("Monospaced", Font.PLAIN, 18));
        drawCentered(g2, sub, HEIGHT / 2 + 20);
        g2.setColor(new Color(255, 220, 50));
        g2.setFont(new Font("Monospaced", Font.BOLD, 22));
        drawCentered(g2, action, HEIGHT / 2 + 85);
    }

    void drawLevelUp(Graphics2D g2) {
        g2.setColor(new Color(5, 10, 25, 210));
        g2.fillRect(0, 0, WIDTH, HEIGHT);
        g2.setColor(new Color(0, 255, 170));
        g2.setFont(new Font("Monospaced", Font.BOLD, 40));
        drawCentered(g2, "SUBIDA DE NIVEL - ELIGE UNA MEJORA", HEIGHT / 2 - 110);

        for (int i = 0; i < 3; i++) {
            int y = HEIGHT / 2 - 40 + i * 75;
            g2.setColor(new Color(20, 30, 55));
            g2.fillRect(WIDTH / 2 - 240, y, 480, 55);
            g2.setColor(new Color(0, 220, 255));
            g2.drawRect(WIDTH / 2 - 240, y, 480, 55);
            g2.setColor(Color.WHITE);
            g2.setFont(new Font("Monospaced", Font.BOLD, 18));
            drawCentered(g2, "[" + (i + 1) + "] " + upgradeNames[i], y + 34);
        }
    }

    void drawCentered(Graphics2D g2, String text, int y) {
        FontMetrics fm = g2.getFontMetrics();
        g2.drawString(text, (WIDTH - fm.stringWidth(text)) / 2, y);
    }

    // Eventos
    @Override public void keyPressed(KeyEvent e) {
        int c = e.getKeyCode();
        if (c < 256) keys[c] = true;
        if ((state == State.MENU || state == State.GAME_OVER) && c == KeyEvent.VK_ENTER) startGame();
        if (state == State.LEVEL_UP) {
            if (c == KeyEvent.VK_1) applyUpgrade(0);
            if (c == KeyEvent.VK_2) applyUpgrade(1);
            if (c == KeyEvent.VK_3) applyUpgrade(2);
        }
    }
    @Override public void keyReleased(KeyEvent e) { if (e.getKeyCode() < 256) keys[e.getKeyCode()] = false; }
    @Override public void keyTyped(KeyEvent e) {}
    @Override public void mouseMoved(MouseEvent e) { mouseX = e.getX(); mouseY = e.getY(); }
    @Override public void mouseDragged(MouseEvent e) { mouseX = e.getX(); mouseY = e.getY(); }
    @Override public void mousePressed(MouseEvent e) { mouseDown = true; }
    @Override public void mouseReleased(MouseEvent e) { mouseDown = false; }
    @Override public void mouseClicked(MouseEvent e) {}
    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}

    // Clases auxiliares
    static class Bullet {
        double x, y, vx, vy; int damage, life = 90;
        Bullet(double x, double y, double vx, double vy, int d) { this.x = x; this.y = y; this.vx = vx; this.vy = vy; this.damage = d; }
    }
    static class Enemy {
        double x, y, speed, angle = 0, rotSpeed = 0.05; int type, radius, hp, damage, xpVal, scoreVal, flash = 0; Color color;
        Enemy(double x, double y, int t, int r, int hp, double sp, int dmg, int xp, int sc, Color c) {
            this.x = x; this.y = y; this.type = t; this.radius = r; this.hp = hp; this.speed = sp;
            this.damage = dmg; this.xpVal = xp; this.scoreVal = sc; this.color = c;
        }
    }
    static class Gem {
        double x, y; int val;
        Gem(double x, double y, int v) { this.x = x; this.y = y; this.val = v; }
    }
    static class Particle {
        double x, y, vx, vy; Color color; int life;
        Particle(double x, double y, double vx, double vy, Color c, int l) { this.x = x; this.y = y; this.vx = vx; this.vy = vy; this.color = c; this.life = l; }
    }
    static class Star {
        double x, y, size;
        Star(double x, double y, double s) { this.x = x; this.y = y; this.size = s; }
        void update(double sp) { y += sp * size; if (y > HEIGHT) y = 0; }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Void Harvester");
        VoidHarvester game = new VoidHarvester();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}