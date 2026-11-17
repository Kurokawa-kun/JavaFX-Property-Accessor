package io.github.kurokawa_kun.annotation.javafx.type;
import lombok.*;

@RequiredArgsConstructor
public enum ParameterType
{
    NO_PARAMETER                    (false, false, false),
    PRIMITIVE_PARAMETER             ( true, false, false),
    OBJECT_PARAMETER                ( true, false, false),
    GENERIC_OBJECT_PARAMETER        ( true,  true, false),
    GENERIC_RAW_OBJECT_PARAMETER    ( true,  true,  true);
    
    private final boolean parameter; //  メソッド呼び出しの際、何かしらのパラメータを渡す
    private final boolean hasGenericTypeInfo;   //  型情報を持っているか
    private final boolean hasRawGenericTypeInfo;   //  型情報をそのまま引数にするか
    
    public boolean hasParameter()
    {
        return this.parameter;
    }
    public boolean hasGenericTypeInfo()
    {
        return this.hasGenericTypeInfo;
    }
    public boolean hasRawGenericTypeInfo()
    {
        return this.hasRawGenericTypeInfo;
    }
}
