package org.multicoder.mcpaintball.common.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;
import org.multicoder.mcpaintball.MCPaintball;

public class MCPaintballSaveData extends SavedData {
    public int RedPoints = 0;
    public int GreenPoints = 0;
    public int BluePoints = 0;
    public boolean MatchStarted = false;
    public boolean GameStarted = false;

    public static final Codec<MCPaintballSaveData> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.INT.fieldOf("red_points").forGetter(MCPaintballSaveData::RedPoints),
            Codec.INT.fieldOf("green_points").forGetter(MCPaintballSaveData::GreenPoints),
            Codec.INT.fieldOf("blue_points").forGetter(MCPaintballSaveData::BluePoints),
            Codec.BOOL.fieldOf("match_started").forGetter(MCPaintballSaveData::MatchStarted),
            Codec.BOOL.fieldOf("game_started").forGetter(MCPaintballSaveData::GameStarted)
    ).apply(instance,MCPaintballSaveData::new));

    public static final SavedDataType<MCPaintballSaveData> TYPE = new SavedDataType<>(Identifier.fromNamespaceAndPath(MCPaintball.MODID,"save_data"),MCPaintballSaveData::new,MCPaintballSaveData.CODEC);

    public int RedPoints(){return RedPoints;}
    public int GreenPoints(){return GreenPoints;}
    public int BluePoints(){return BluePoints;}
    public boolean MatchStarted(){return MatchStarted;}
    public boolean GameStarted(){return GameStarted;}

    public MCPaintballSaveData(){

    }
    public MCPaintballSaveData(int red,int green,int blue,boolean match,boolean game){
        RedPoints = red;
        GreenPoints = green;
        BluePoints = blue;
        MatchStarted = match;
        GameStarted = game;
    }

    public boolean StartMatch(){
        if(!GameStarted){
            MatchStarted = true;
            setDirty(true);
            return true;
        }
        return false;
    }
    public boolean StopMatch(){
        if(!GameStarted){
            MatchStarted = false;
            setDirty(true);
            return true;
        }
        return false;
    }
    public boolean StartGame(){
        if(MatchStarted){
            GameStarted = true;
            setDirty(true);
            return true;
        }
        return false;
    }
    public boolean StopGame(){
        if(MatchStarted){
            GameStarted = false;
            setDirty(true);
            return true;
        }
        return false;
    }

}
