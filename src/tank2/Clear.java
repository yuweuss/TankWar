//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package tank2;

class Clear {
    int type;
    Object object;

    Clear() {
    }

    public void type(int t, Object o) {
        this.type = t;
        this.object = o;
    }

    public void removeTrash() {
        switch (this.type) {
            case 1:
                GameFrame.walls.remove(this.object);
                break;
            case 2:
                GameFrame.hWalls.remove(this.object);
                break;
            case 3:
                GameFrame.rivers.remove(this.object);
                break;
            case 4:
                GameFrame.trees.remove(this.object);
                break;
            case 5:
                Home.setHomeLocation(-50, -50);
        }

    }
}
