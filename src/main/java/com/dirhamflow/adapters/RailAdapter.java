package com.dirhamflow.adapters;

import com.dirhamflow.model.SettlementRecord;
import java.util.List;

public interface RailAdapter {
    String getRailName();
    List<SettlementRecord> fetchStatement(String window);
}
