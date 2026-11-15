package io.github.kurokawa_kun.annotation.javafx.descriptor;

public class GenericRawObjectSetterMethodDescriptor extends MethodDescriptor
{
    public GenericRawObjectSetterMethodDescriptor(String targetMethodName, String genericTypeNames)
    {
        super();
        this.setFormat(Format.makeSetterInstance());
        this.logic = Logic.makeVoidGenericRawObjectLogic();
        this.logic.setTargetMethodName(targetMethodName);
        this.logic.setGenericTypeNames(genericTypeNames);
    }
}
