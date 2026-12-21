package uk.antiperson.autotorch;

import org.bukkit.configuration.serialization.ConfigurationSerializable;
import org.jetbrains.annotations.NotNull;
import uk.antiperson.autotorch.config.PlayerConfig;

import java.util.HashMap;
import java.util.Map;

public class TorchPlacerSettings implements ConfigurationSerializable {

    private short radius;
    private short lightLevel;
    private short yMin;
    private short yMax;
    private TorchLocation torchLocation;
    private WallTorchSide wallSide;
    private short wallTorchHeight;
    private boolean attachToWalls;
    private boolean placingEnabled;

    public short getRadius() {
        return radius;
    }

    public short getLightLevel() {
        return lightLevel;
    }

    public short getyMin() {
        return yMin;
    }

    public short getyMax() {
        return yMax;
    }

    public TorchLocation getTorchLocation() {
        return torchLocation;
    }

    public WallTorchSide getWallSide() {
        return wallSide;
    }

    public short getWallTorchHeight() {
        return wallTorchHeight;
    }

    public boolean isAttachToWalls() {
        return attachToWalls;
    }

    public boolean isPlacingEnabled() {
        return placingEnabled;
    }

    public void setRadius(short radius) {
        this.radius = radius;
    }

    public void setLightLevel(short lightLevel) {
        this.lightLevel = lightLevel;
    }

    public void setyMin(short yMin) {
        this.yMin = yMin;
    }

    public void setyMax(short yMax) {
        this.yMax = yMax;
    }

    public void setTorchLocation(TorchLocation torchLocation) {
        this.torchLocation = torchLocation;
    }

    public void setAttachToWalls(boolean attachToWalls) {
        this.attachToWalls = attachToWalls;
    }

    public void setPlacingEnabled(boolean placingEnabled) {
        this.placingEnabled = placingEnabled;
    }

    public void setWallTorchHeight(short wallTorchHeight) {
        this.wallTorchHeight = wallTorchHeight;
    }

    public void setWallSide(WallTorchSide wallSide) {
        this.wallSide = wallSide;
    }

    @Override
    public @NotNull Map<String, Object> serialize() {
        Map<String, Object> map = new HashMap<>();
        map.put("radius", radius);
        map.put("light-level", lightLevel);
        map.put("y-min", yMin);
        map.put("y-max", yMax);
        map.put("torch-location", torchLocation.name());
        map.put("wall-side", wallSide.name());
        map.put("wall-torch-height", wallTorchHeight);
        map.put("attach-to-walls", attachToWalls);
        map.put("placing-enabled", placingEnabled);
        return map;
    }

    public TorchPlacerSettings deserialize(Map<String, Object> map) {
        setRadius((short) map.get("radius"));
        setLightLevel((short) map.get("light-level"));
        setyMin((short) map.get("y-min"));
        setyMax((short) map.get("y-max"));
        setTorchLocation(TorchLocation.valueOf((String) map.get("torch-location")));
        setWallSide(WallTorchSide.valueOf((String) map.get("wall-side")));
        setWallTorchHeight((short) map.get("wall-torch-height"));
        setAttachToWalls((boolean) map.get("attach-to-walls"));
        setPlacingEnabled((boolean) map.get("placing-enabled"));
        return this;
    }

    public enum TorchLocation {
        HAND,
        OFF_HAND,
        INVENTORY
    }

    public enum WallTorchSide {
        RIGHT,
        LEFT
    }
}
