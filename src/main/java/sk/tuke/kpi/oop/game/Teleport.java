package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.framework.Player;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.gamelib.Scene;

public class Teleport extends AbstractActor {
    private Teleport destinationTeleport;
    private Animation normalAnimation;
    private boolean teleported;

    public Teleport(Teleport destinationTeleport) {
        this.destinationTeleport = destinationTeleport;
        normalAnimation = new Animation("sprites/lift.png", 48, 48, 100);
        setAnimation(normalAnimation);
        this.teleported = false;
    }

    public Teleport getDestination() {
        return destinationTeleport;
    }

    public void setDestination(Teleport destinationTeleport) {
        if (this != destinationTeleport) {
            this.destinationTeleport = destinationTeleport;
        } else {
            System.out.println("Cannot set the same teleport as destination");
        }
    }

    private Player getPlayer() {
        Scene scene = getScene();
        if (scene == null) return null;
        return scene.getFirstActorByType(Player.class);
    }

    private boolean isPlayerInside(Player player) {
        int playerCenterX = player.getPosX() + player.getAnimation().getWidth() / 2;
        int playerCenterY = player.getPosY() + player.getAnimation().getHeight() / 2;
        int teleportCenterX = getPosX() + normalAnimation.getWidth() / 2;
        int teleportCenterY = getPosY() + normalAnimation.getHeight() / 2;

        return Math.abs(playerCenterX - teleportCenterX) <= normalAnimation.getWidth() / 2 &&
            Math.abs(playerCenterY - teleportCenterY) <= normalAnimation.getHeight() / 2;
    }

    public void teleportPlayer(Player player) {
        if (player == null || this.destinationTeleport == null || this.teleported) {
            return;
        }

        if (isPlayerInside(player)) {
            player.setPosition(
                this.destinationTeleport.getPosX() + this.destinationTeleport.getAnimation().getWidth() / 2 - player.getAnimation().getWidth() / 2,
                this.destinationTeleport.getPosY() + this.destinationTeleport.getAnimation().getHeight() / 2 - player.getAnimation().getHeight() / 2
            );

            this.teleported = true;
            this.destinationTeleport.setTeleported(true);
        }
    }

    public void resetTeleport() {
        Player player = getPlayer();
        if (player == null) return;

        if (!isPlayerInside(player)) {
            this.teleported = false;
            if (this.destinationTeleport != null) {
                this.destinationTeleport.setTeleported(false);
            }
        }
    }

    public void act() {
        Player player = getPlayer();
        if (player != null) {
            teleportPlayer(player);
        }
        resetTeleport();
    }

    public boolean isTeleported() {
        return teleported;
    }

    public void setTeleported(boolean teleported) {
        this.teleported = teleported;
    }
}
