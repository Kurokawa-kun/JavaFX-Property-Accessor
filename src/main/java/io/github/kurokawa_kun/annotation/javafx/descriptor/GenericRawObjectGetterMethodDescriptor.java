package io.github.kurokawa_kun.annotation.javafx.descriptor;

public class GenericRawObjectGetterMethodDescriptor extends MethodDescriptor
{
    public GenericRawObjectGetterMethodDescriptor(String targetMethodName, String genericTypeNames)
    {
        super();
        this.setFormat(Format.makeGetterInstance());
        this.logic = Logic.makeReturnGenericRawObjectLogic();
        this.logic.setTargetMethodName(targetMethodName);
        this.logic.setGenericTypeNames(genericTypeNames);
    }
}
