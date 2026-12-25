SCRIPT_START
{
    LVAR_INT bIsOnDating int1
    
    SCRIPT_NAME ehidate

    GOSUB unlock_dating_interiors

    WHILE TRUE
        WAIT 0
        GET_SCRIPT_STRUCT_NAMED GFDATE (bIsOnDating)
        IF NOT bIsOnDating = 0
            WHILE TRUE
                WAIT 0
                CLEO_CALL ReadGlobalVar 0 (390)(int1)
                IF NOT IS_LOCAL_VAR_BIT_SET_CONST int1 1
                    BREAK
                ENDIF
            ENDWHILE
            GOSUB unlock_dating_interiors
        ENDIF
        WAIT 250
    ENDWHILE

    unlock_dating_interiors:
    READ_INT_FROM_INI_FILE "cleo\EHI.ini" "Settings" "Diner1" (int1)
    IF int1 = TRUE
        SWITCH_ENTRY_EXIT DINER1 TRUE
    ENDIF
    READ_INT_FROM_INI_FILE "cleo\EHI.ini" "Settings" "Diner2" (int1)
    IF int1 = TRUE
        SWITCH_ENTRY_EXIT DINER2 TRUE
    ENDIF
    READ_INT_FROM_INI_FILE "cleo\EHI.ini" "Settings" "SecretValley" (int1)
    IF int1 = TRUE
        SWITCH_ENTRY_EXIT REST2 TRUE
    ENDIF
    READ_INT_FROM_INI_FILE "cleo\EHI.ini" "Settings" "WorldOfCoq" (int1)
    IF int1 = TRUE
        SWITCH_ENTRY_EXIT FDREST1 TRUE
    ENDIF
    RETURN
}
SCRIPT_END

{
    LVAR_INT var //In
    LVAR_INT value scriptSpace finalOffset

    ReadGlobalVar:
    READ_MEMORY 0x00468D5E 4 1 (scriptSpace)
    finalOffset = var * 4
    finalOffset += scriptSpace
    READ_MEMORY finalOffset 4 FALSE (value)
    CLEO_RETURN 0 (value)
}