package creativemaybeno.wakelock;

import creativemaybeno.wakelock.Messages;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import io.flutter.plugin.common.StandardMessageCodec;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Messages {

    public static class IsEnabledMessage {
        private Boolean enabled;

        static IsEnabledMessage fromMap(Map<String, Object> map) {
            IsEnabledMessage isEnabledMessage = new IsEnabledMessage();
            isEnabledMessage.enabled = (Boolean) map.get("enabled");
            return isEnabledMessage;
        }

        public Boolean getEnabled() {
            return this.enabled;
        }

        public void setEnabled(Boolean bool) {
            this.enabled = bool;
        }

        Map<String, Object> toMap() {
            HashMap map = new HashMap();
            map.put("enabled", this.enabled);
            return map;
        }
    }

    public static class ToggleMessage {
        private Boolean enable;

        static ToggleMessage fromMap(Map<String, Object> map) {
            ToggleMessage toggleMessage = new ToggleMessage();
            toggleMessage.enable = (Boolean) map.get("enable");
            return toggleMessage;
        }

        public Boolean getEnable() {
            return this.enable;
        }

        public void setEnable(Boolean bool) {
            this.enable = bool;
        }

        Map<String, Object> toMap() {
            HashMap map = new HashMap();
            map.put("enable", this.enable);
            return map;
        }
    }

    public interface WakelockApi {

        public final class CC {
            public static MessageCodec<Object> getCodec() {
                return WakelockApiCodec.INSTANCE;
            }

            public static void lambda$setup$0(WakelockApi wakelockApi, Object obj, BasicMessageChannel.Reply reply) {
                ToggleMessage toggleMessage;
                HashMap map = new HashMap();
                try {
                    toggleMessage = (ToggleMessage) ((ArrayList) obj).get(0);
                } catch (Error | RuntimeException e) {
                    map.put("error", Messages.wrapError(e));
                }
                if (toggleMessage == null) {
                    throw new NullPointerException("msgArg unexpectedly null.");
                }
                wakelockApi.toggle(toggleMessage);
                map.put("result", null);
                reply.reply(map);
            }

            public static void lambda$setup$1(WakelockApi wakelockApi, Object obj, BasicMessageChannel.Reply reply) {
                HashMap map = new HashMap();
                try {
                    map.put("result", wakelockApi.isEnabled());
                } catch (Error | RuntimeException e) {
                    map.put("error", Messages.wrapError(e));
                }
                reply.reply(map);
            }

            public static void setup(BinaryMessenger binaryMessenger, final WakelockApi wakelockApi) {
                BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.WakelockApi.toggle", getCodec());
                if (wakelockApi != null) {
                    basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() {
                        @Override
                        public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                            Messages.WakelockApi.CC.lambda$setup$0(wakelockApi, obj, reply);
                        }
                    });
                } else {
                    basicMessageChannel.setMessageHandler(null);
                }
                BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.WakelockApi.isEnabled", getCodec());
                if (wakelockApi != null) {
                    basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() {
                        @Override
                        public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                            Messages.WakelockApi.CC.lambda$setup$1(wakelockApi, obj, reply);
                        }
                    });
                } else {
                    basicMessageChannel2.setMessageHandler(null);
                }
            }
        }

        IsEnabledMessage isEnabled();

        void toggle(ToggleMessage toggleMessage);
    }

    private static class WakelockApiCodec extends StandardMessageCodec {
        public static final WakelockApiCodec INSTANCE = new WakelockApiCodec();

        private WakelockApiCodec() {
        }

        @Override
        protected Object readValueOfType(byte b, ByteBuffer byteBuffer) {
            return b != -128 ? b != -127 ? super.readValueOfType(b, byteBuffer) : ToggleMessage.fromMap((Map) readValue(byteBuffer)) : IsEnabledMessage.fromMap((Map) readValue(byteBuffer));
        }

        @Override
        protected void writeValue(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
            if (obj instanceof IsEnabledMessage) {
                byteArrayOutputStream.write(128);
                writeValue(byteArrayOutputStream, ((IsEnabledMessage) obj).toMap());
            } else if (!(obj instanceof ToggleMessage)) {
                super.writeValue(byteArrayOutputStream, obj);
            } else {
                byteArrayOutputStream.write(129);
                writeValue(byteArrayOutputStream, ((ToggleMessage) obj).toMap());
            }
        }
    }

    private static Map<String, Object> wrapError(Throwable th) {
        HashMap map = new HashMap();
        map.put("message", th.toString());
        map.put("code", th.getClass().getSimpleName());
        map.put("details", null);
        return map;
    }
}
