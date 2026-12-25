SCRIPT_START
{
    LVAR_INT scplayer tText iCounter iRed iGreen iBlue iAlpha iFloor iToFloor
    LVAR_FLOAT fPosX fPosY float1 fHeight x y z
    
    SCRIPT_NAME ehiele

    GET_LABEL_POINTER Buffer (tText)
    
    GET_PLAYER_CHAR 0 scplayer

    GET_HUD_COLOUR 4 iRed iGreen iBlue iAlpha
    
    iFloor = 1
    WHILE TRUE
        WAIT 0
        IF IS_PLAYER_PLAYING scplayer
        AND IS_CHAR_ON_FOOT scplayer
        AND NOT IS_CHAR_DEAD scplayer
            
            IF IS_CHAR_IN_AREA_ON_FOOT_3D scplayer 1771.3 -1317.8 22.0 1834.9 -1295.711 125.0 0
                GOSUB get_current_floor
                GOSUB get_height_from_floor
                IF LOCATE_CHAR_ON_FOOT_3D scplayer 1787.638 -1306.524 fHeight 1.0 1.0 1.0 1
                    PRINT_HELP_FOREVER GYM1_60
                    SET_PLAYER_CONTROL 0 FALSE
                    iToFloor = iFloor
                    WHILE TRUE
                        WAIT 0
                        IF IS_KEY_JUST_PRESSED 83
                        OR IS_KEY_JUST_PRESSED 40
                            IF iToFloor > 1
                                --iToFloor
                                GET_AUDIO_SFX_VOLUME float1
                                CALL_METHOD 0x506EA0 0xB6BC90 3 0 (1.0 float1 3)
                            ENDIF
                        ENDIF
                        IF IS_KEY_JUST_PRESSED 87
                        OR IS_KEY_JUST_PRESSED 38
                            IF iToFloor < 19
                                ++iToFloor
                                GET_AUDIO_SFX_VOLUME float1
                                CALL_METHOD 0x506EA0 0xB6BC90 3 0 (1.0 float1 3)
                            ENDIF
                        ENDIF
                        GET_FIXED_XY_ASPECT_RATIO 116.0 160.0 fPosX fPosY
                        DRAW_TEXTURE_PLUS 0 DRAW_EVENT_BEFORE_HUD fPosX fPosY 180.0 25.0 0.0 0.0 TRUE 0 0 0 0 0 200
                        IF iFloor = 1
                            STRING_FORMAT tText "%ist Floor" iFloor
                        ENDIF
                        IF iFloor = 2
                            STRING_FORMAT tText "%ind Floor" iFloor
                        ENDIF
                        IF iFloor = 3
                            STRING_FORMAT tText "%ird Floor" iFloor
                        ENDIF
                        IF iFloor >= 4
                            STRING_FORMAT tText "%ith Floor" iFloor
                        ENDIF
                        GET_FIXED_XY_ASPECT_RATIO 66.5 150.0 fPosX fPosY
                        DRAW_STRING_EXT $tText DRAW_EVENT_BEFORE_HUD fPosX fPosY 0.5 1.0 TRUE FONT_SUBTITLES 1 ALIGN_CENTER 150.0 FALSE iRed iGreen iBlue iAlpha 0 0 0 0 0 0 FALSE 0 0 0 0
                        GET_FIXED_XY_ASPECT_RATIO 106.5 150.0 fPosX fPosY
                        IF iFloor < iToFloor
                            DRAW_STRING_EXT "~u~" DRAW_EVENT_BEFORE_HUD fPosX fPosY 0.5 1.0 TRUE FONT_SUBTITLES 1 ALIGN_CENTER 150.0 FALSE iRed iGreen iBlue iAlpha 0 0 0 0 0 0 FALSE 0 0 0 0
                        ENDIF
                        IF iFloor > iToFloor
                            DRAW_STRING_EXT "~d~" DRAW_EVENT_BEFORE_HUD fPosX fPosY 0.5 1.0 TRUE FONT_SUBTITLES 1 ALIGN_CENTER 150.0 FALSE iRed iGreen iBlue iAlpha 0 0 0 0 0 0 FALSE 0 0 0 0
                        ENDIF
                        IF iFloor = iToFloor
                            GET_FIXED_XY_ASPECT_RATIO 116.5 150.0 fPosX fPosY
                            DRAW_STRING_EXT "=" DRAW_EVENT_BEFORE_HUD fPosX fPosY 0.5 1.0 TRUE FONT_SUBTITLES 1 ALIGN_CENTER 150.0 FALSE iRed iGreen iBlue iAlpha 0 0 0 0 0 0 FALSE 0 0 0 0
                        ENDIF
                        IF iToFloor = 1
                            STRING_FORMAT tText "%ist Floor" iToFloor
                        ENDIF
                        IF iToFloor = 2
                            STRING_FORMAT tText "%ind Floor" iToFloor
                        ENDIF
                        IF iToFloor = 3
                            STRING_FORMAT tText "%ird Floor" iToFloor
                        ENDIF
                        IF iToFloor >= 4
                            STRING_FORMAT tText "%ith Floor" iToFloor
                        ENDIF
                        GET_FIXED_XY_ASPECT_RATIO 164.5 150.0 fPosX fPosY
                        DRAW_STRING_EXT $tText DRAW_EVENT_BEFORE_HUD fPosX fPosY 0.5 1.0 TRUE FONT_SUBTITLES 1 ALIGN_CENTER 150.0 FALSE iRed iGreen iBlue iAlpha 0 0 0 0 0 0 FALSE 0 0 0 0
                        GOSUB get_height_from_destination_floor
                        GET_GROUND_Z_FOR_3D_COORD 1787.638 -1308.524 fHeight fHeight
                        fHeight += 0.45
                        IF IS_BUTTON_JUST_PRESSED 0 16
                            IF NOT iToFloor = iFloor
                                SET_PLAYER_CONTROL 0 TRUE
                                CLEAR_HELP
                                DO_FADE 250 FADE_OUT
                                WAIT 250
                                SET_CHAR_HEADING scplayer 180.0
                                SET_CAMERA_BEHIND_PLAYER
                                SET_CHAR_COORDINATES scplayer 1787.638 -1308.524 fHeight
                                WAIT 250
                                DO_FADE 250 FADE_IN
                                BREAK
                            ELSE
                                GET_AUDIO_SFX_VOLUME float1
                                CALL_METHOD 0x506EA0 0xB6BC90 3 0 (1.0 float1 4)
                            ENDIF
                        ENDIF
                        IF IS_BUTTON_JUST_PRESSED 0 15
                            SET_PLAYER_CONTROL 0 TRUE
                            CLEAR_HELP
                            BREAK
                        ENDIF
                    ENDWHILE
                    GOSUB get_height_from_floor
                    WHILE TRUE
                        WAIT 0
                        IF NOT LOCATE_CHAR_ON_FOOT_3D scplayer 1787.638 -1306.524 fHeight 1.3 1.3 1.3 0
                            BREAK
                        ENDIF
                    ENDWHILE
                ENDIF
            ENDIF
        ENDIF
    ENDWHILE

    get_current_floor:
    GET_CHAR_COORDINATES scplayer x y z
    IF z > 22.2
        iFloor = 1
        IF z > 27.6
            iFloor = 2
            IF z > 33.1
                iFloor = 3
                IF z > 38.5
                    iFloor = 4
                    IF z > 44.0
                        iFloor = 5
                        IF z > 49.4
                            iFloor = 6
                            IF z > 54.9
                                iFloor = 7
                                IF z > 60.3
                                    iFloor = 8
                                    IF z > 65.8
                                        iFloor = 9
                                        IF z > 71.2
                                            iFloor = 10
                                            IF z > 76.6
                                                iFloor = 11
                                                IF z > 82.1
                                                    iFloor = 12
                                                    IF z > 87.5
                                                        iFloor = 13
                                                        IF z > 93.0
                                                            iFloor = 14
                                                            IF z > 98.4
                                                                iFloor = 15
                                                                IF z > 103.8
                                                                    iFloor = 16
                                                                    IF z > 109.3
                                                                        iFloor = 17
                                                                        IF z > 114.8
                                                                            iFloor = 18
                                                                            IF z > 120.2
                                                                                iFloor = 19
                                                                            ENDIF
                                                                        ENDIF
                                                                    ENDIF
                                                                ENDIF
                                                            ENDIF
                                                        ENDIF
                                                    ENDIF
                                                ENDIF
                                            ENDIF
                                        ENDIF
                                    ENDIF
                                ENDIF
                            ENDIF
                        ENDIF
                    ENDIF
                ENDIF
            ENDIF
        ENDIF
    ENDIF
    RETURN

    get_height_from_floor:
    SWITCH iFloor
        CASE 1
            fHeight = 22.216
        BREAK
        CASE 2
            fHeight = 27.672
        BREAK
        CASE 3
            fHeight = 33.125
        BREAK
        CASE 4
            fHeight = 38.578
        BREAK
        CASE 5
            fHeight = 44.039
        BREAK
        CASE 6
            fHeight = 49.445
        BREAK
        CASE 7
            fHeight = 54.906
        BREAK
        CASE 8
            fHeight = 60.359
        BREAK
        CASE 9
            fHeight = 65.812
        BREAK
        CASE 10
            fHeight = 71.273
        BREAK
        CASE 11
            fHeight = 76.672
        BREAK
        CASE 12
            fHeight = 82.133
        BREAK
        CASE 13
            fHeight = 87.586
        BREAK
        CASE 14
            fHeight = 93.039
        BREAK
        CASE 15
            fHeight = 98.5
        BREAK
        CASE 16
            fHeight = 103.898
        BREAK
        CASE 17
            fHeight = 109.359
        BREAK
        CASE 18
            fHeight = 114.812
        BREAK
        CASE 19
            fHeight = 120.265
        BREAK
    ENDSWITCH
    RETURN

    get_height_from_destination_floor:
    SWITCH iToFloor
        CASE 1
            fHeight = 22.216
        BREAK
        CASE 2
            fHeight = 27.672
        BREAK
        CASE 3
            fHeight = 33.125
        BREAK
        CASE 4
            fHeight = 38.578
        BREAK
        CASE 5
            fHeight = 44.039
        BREAK
        CASE 6
            fHeight = 49.445
        BREAK
        CASE 7
            fHeight = 54.906
        BREAK
        CASE 8
            fHeight = 60.359
        BREAK
        CASE 9
            fHeight = 65.812
        BREAK
        CASE 10
            fHeight = 71.273
        BREAK
        CASE 11
            fHeight = 76.672
        BREAK
        CASE 12
            fHeight = 82.133
        BREAK
        CASE 13
            fHeight = 87.586
        BREAK
        CASE 14
            fHeight = 93.039
        BREAK
        CASE 15
            fHeight = 98.5
        BREAK
        CASE 16
            fHeight = 103.898
        BREAK
        CASE 17
            fHeight = 109.359
        BREAK
        CASE 18
            fHeight = 114.812
        BREAK
        CASE 19
            fHeight = 120.265
        BREAK
    ENDSWITCH
    RETURN
}
SCRIPT_END

Buffer:
DUMP
00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 
ENDDUMP