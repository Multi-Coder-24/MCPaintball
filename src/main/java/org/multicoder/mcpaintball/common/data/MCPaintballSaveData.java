package org.multicoder.mcpaintball.common.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;
import org.multicoder.mcpaintball.MCPaintball;
import org.multicoder.mcpaintball.common.event.MCPaintballGameEvents;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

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
        if(this.GameStarted){
            this.MatchStarted = true;
            this.setDirty(true);
            MCPaintballGameEvents.INSTANCE = this;
            return true;
        }
        return false;
    }
    public boolean StopMatch(){
        if(this.GameStarted){
            this.MatchStarted = false;
            this.setDirty(true);
            MCPaintballGameEvents.INSTANCE = this;
            return true;
        }
        return false;
    }
    public boolean StartGame(){
        if(!this.MatchStarted){
            this.GameStarted = true;
            this.setDirty(true);
            MCPaintballGameEvents.INSTANCE = this;
            return true;
        }
        return false;
    }
    public boolean StopGame(){
        if(!this.MatchStarted){
            this.GameStarted = false;
            this.RedPoints = 0;
            this.GreenPoints = 0;
            this.BluePoints = 0;
            this.setDirty(true);
            MCPaintballGameEvents.INSTANCE = this;
            return true;
        }
        return false;
    }

    public void IncrementRed(){
        this.RedPoints += 1;
        this.setDirty(true);
        MCPaintballGameEvents.INSTANCE = this;
    }
    public void IncrementGreen(){
        this.GreenPoints += 1;
        this.setDirty(true);
        MCPaintballGameEvents.INSTANCE = this;
    }
    public void IncrementBlue(){
        this.BluePoints += 1;
        this.setDirty(true);
        MCPaintballGameEvents.INSTANCE = this;
    }

    public int WinningTeam(){
        List<Integer> Points = new ArrayList<>();
        Points.add(RedPoints);
        Points.add(GreenPoints);
        Points.add(BluePoints);
        return Points.indexOf(Points.stream().max(Comparator.naturalOrder()).get());
    }

}
