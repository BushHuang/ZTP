package com.oneday.text.listener;

import com.oneday.text.listener.ITagHandlerConfig;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J\u0018\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/oneday/text/listener/ISupplementHandler;", "Config", "Lcom/oneday/text/listener/ITagHandlerConfig;", "", "initSupplementHandler", "Lcom/oneday/text/listener/ITagHandler;", "tagName", "", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public interface ISupplementHandler<Config extends ITagHandlerConfig> {
    ITagHandler<Config> initSupplementHandler(String tagName);
}
