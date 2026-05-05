package com.ubtechinc.cadebot_demo.ambientlight.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.ubtechinc.cadebot_demo.R;
import com.ubtechinc.cadebot_demo.ambientlight.data.AmbientLightData;
import com.ubtechinc.cadebot_demo.ambientlight.interfaces.AmbientLightItemClickListener;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public class AmbientLightAdapter extends RecyclerView.Adapter<AmbientLightViewHolder> {
    private AmbientLightItemClickListener clickListener;
    private List<AmbientLightData> dataList;

    public void setDataList(List<AmbientLightData> dataList) {
        this.dataList = dataList;
    }

    public void setItemClickListener(AmbientLightItemClickListener clickListener) {
        this.clickListener = clickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public AmbientLightViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.list_ambient_light_item, parent, false);
        return new AmbientLightViewHolder(view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(AmbientLightViewHolder holder, int position) {
        holder.bindData(position, this.dataList.get(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<AmbientLightData> list = this.dataList;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    class AmbientLightViewHolder extends RecyclerView.ViewHolder {
        public TextView lightingEffect;

        public AmbientLightViewHolder(View itemView) {
            super(itemView);
            this.lightingEffect = (TextView) itemView.findViewById(R.id.tv_ambient_light_item);
        }

        public void bindData(final int position, final AmbientLightData ambientLightData) {
            this.lightingEffect.setText(ambientLightData.text_res);
            this.lightingEffect.setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.ambientlight.adapter.AmbientLightAdapter$AmbientLightViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m54xfd47c28e(position, ambientLightData, view);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$bindData$0$com-ubtechinc-cadebot_demo-ambientlight-adapter-AmbientLightAdapter$AmbientLightViewHolder, reason: not valid java name */
        /* synthetic */ void m54xfd47c28e(int position, AmbientLightData ambientLightData, View view) {
            if (AmbientLightAdapter.this.clickListener != null) {
                AmbientLightAdapter.this.clickListener.onItemClick(position, ambientLightData);
            }
        }
    }
}
