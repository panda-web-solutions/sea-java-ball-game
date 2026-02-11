package ball_game;

public class Ball {
    public int _x, _y, _w, _h;
    private int _dirX, _dirY;
    public static int _worldW, _worldH;

    public Ball(int x, int y, int w, int h, int dirX, int dirY) {
        _x = x;
        _y = y;
        _w = w;
        _h = h;
        _dirX = dirX;
        _dirY = dirY;
    }

    public Ball(int x, int y, int w, int h) {
        this(x, y, w, h, 1, 1);
    }

    public static void setWorld(int w, int h) {
        _worldW = w;
        _worldH = h;
    }

    public void move() {
        _x += _dirX;
        _y += _dirY;

        // Left
        if (_x <= 0) {
            _x = 0;
            _dirX = -_dirX;
        }
        // Right
        if (_x >= Ball._worldW - _w) {
            _x = Ball._worldW - _w;
            _dirX = -_dirX;
        }
        // Top
        if (_y <= 0) {
            _y = 0;
            _dirY = -_dirY;
        }
        // Bottom
        if (_y >= Ball._worldH - _h) {
            _y = Ball._worldH - _h;
            _dirY = -_dirY;
        }
    }
}
