package com.world.lightningplane;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

/**
 * 战机选择界面
 * 提供3款战机选择：小余机、小贾机、小清机
 */
public class PlaneSelectionActivity extends Activity implements OnClickListener {
    
    // 战机类型常量
    public static final int PLANE_XIAOYU = 1;
    public static final int PLANE_XIAOJIA = 2;
    public static final int PLANE_XIAOQING = 3;
    
    // UI组件
    private LinearLayout planeXiaoyu, planeXiaojia, planeXiaoqing;
    private ImageView previewImage;
    private Button btnStartGame, btnBack;
    
    // 战机数据
    private PlaneData[] planeDataArray;
    
    // 当前选中的战机
    private int selectedPlane = PLANE_XIAOYU;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.plane_selection);
        
        initViews();
        setListeners();
        updateSelection();
    }
    
    private void initViews() {
        planeXiaoyu = findViewById(R.id.plane_xiaoyu);
        planeXiaojia = findViewById(R.id.plane_xiaojia);
        planeXiaoqing = findViewById(R.id.plane_xiaoqing);
        previewImage = findViewById(R.id.preview_image);
        btnStartGame = findViewById(R.id.btn_start_game);
        btnBack = findViewById(R.id.btn_back);
        
        // 初始化战机数据
        initPlaneData();
    }
    
    private void initPlaneData() {
        // 创建战机数据数组
        planeDataArray = new PlaneData[3];
        planeDataArray[0] = new PlaneData(PLANE_XIAOYU, "小余机", 8, 6, 7, 100, R.drawable.plane_xiaoyu);
        planeDataArray[1] = new PlaneData(PLANE_XIAOJIA, "小贾机", 6, 8, 6, 120, R.drawable.plane_xiaojia);
        planeDataArray[2] = new PlaneData(PLANE_XIAOQING, "小清机", 7, 7, 8, 110, R.drawable.plane_xiaoqing);
    }
    
    private void setListeners() {
        planeXiaoyu.setOnClickListener(this);
        planeXiaojia.setOnClickListener(this);
        planeXiaoqing.setOnClickListener(this);
        btnStartGame.setOnClickListener(this);
        btnBack.setOnClickListener(this);
    }
    
    @Override
    public void onClick(View view) {
        if (view == planeXiaoyu) {
            selectedPlane = PLANE_XIAOYU;
            updateSelection();
        } else if (view == planeXiaojia) {
            selectedPlane = PLANE_XIAOJIA;
            updateSelection();
        } else if (view == planeXiaoqing) {
            selectedPlane = PLANE_XIAOQING;
            updateSelection();
        } else if (view == btnStartGame) {
            startGame();
        } else if (view == btnBack) {
            finish();
        }
    }
    
    private void updateSelection() {
        // 重置所有战机的选中状态
        planeXiaoyu.setBackgroundResource(R.drawable.blue_button_normal);
        planeXiaojia.setBackgroundResource(R.drawable.blue_button_normal);
        planeXiaoqing.setBackgroundResource(R.drawable.blue_button_normal);
        
        // 设置当前选中战机的背景和预览
        PlaneData selectedPlaneData = getSelectedPlaneData();
        if (selectedPlaneData != null) {
            switch (selectedPlane) {
                case PLANE_XIAOYU:
                    planeXiaoyu.setBackgroundResource(R.drawable.blue_button_pressed);
                    break;
                case PLANE_XIAOJIA:
                    planeXiaojia.setBackgroundResource(R.drawable.blue_button_pressed);
                    break;
                case PLANE_XIAOQING:
                    planeXiaoqing.setBackgroundResource(R.drawable.blue_button_pressed);
                    break;
            }
            
            // 更新预览图片
            previewImage.setImageResource(selectedPlaneData.getImageResourceId());
        }
        
        // 启用开始游戏按钮
        btnStartGame.setEnabled(true);
    }
    
    private PlaneData getSelectedPlaneData() {
        for (PlaneData planeData : planeDataArray) {
            if (planeData.getId() == selectedPlane) {
                return planeData;
            }
        }
        return null;
    }
    
    private void startGame() {
        // 保存选中的战机到SharedPreferences
        SharedPreferences prefs = getSharedPreferences("PlaneSelection", MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putInt("selected_plane", selectedPlane);
        editor.apply();
        
        // 显示选择确认信息
        PlaneData selectedPlaneData = getSelectedPlaneData();
        if (selectedPlaneData != null) {
            String message = String.format("已选择%s！攻击力:%d 防御力:%d 速度:%d 生命值:%d", 
                selectedPlaneData.getName(), 
                selectedPlaneData.getAttackPower(),
                selectedPlaneData.getDefensePower(),
                selectedPlaneData.getSpeed(),
                selectedPlaneData.getHealth());
            Toast.makeText(this, message, Toast.LENGTH_LONG).show();
        }
        
        // 跳转到游戏界面
        Intent intent = new Intent(this, FinalPlaneActivity.class);
        startActivity(intent);
        finish();
    }
    
    private String getPlaneName(int planeType) {
        switch (planeType) {
            case PLANE_XIAOYU:
                return "小余机";
            case PLANE_XIAOJIA:
                return "小贾机";
            case PLANE_XIAOQING:
                return "小清机";
            default:
                return "未知战机";
        }
    }
    
    /**
     * 获取当前选中的战机类型
     */
    public static int getSelectedPlane(SharedPreferences prefs) {
        return prefs.getInt("selected_plane", PLANE_XIAOYU);
    }
}
