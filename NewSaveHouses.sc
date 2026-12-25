SCRIPT_START
{
    LVAR_INT scplayer pSavePickup iFlags iSavingFlags
    LVAR_INT int1 int2 int3
    LVAR_INT pBuyPropertyPickup[2] pPropertyBlip[2] iPropertyPrice[2]
    LVAR_FLOAT fBuyPropertyPickupX[2] fBuyPropertyPickupY[2] fBuyPropertyPickupZ[2]
    LVAR_FLOAT fEnexX[2] fEnexY[2] fEnexZ[2]

    svlabig:

    CONST_INT flag_HasSavePickupBeenCreated         0
    CONST_INT flag_JustSavingAGame                  1

    SCRIPT_NAME SVLABIG

    SET_SCRIPT_EVENT_SAVE_CONFIRMATION 1 removeStuffsBeforeSavingAndUpdateSaveFile int1

    IF NOT DOES_DIRECTORY_EXIST "cleo\cleo_saves\svlabig"
        CREATE_DIRECTORY "cleo\cleo_saves\svlabig"
    ENDIF

    GET_CURRENT_SAVE_SLOT (int1)
    ALLOCATE_MEMORY 128 int2
    STRING_FORMAT int2 "cleo\cleo_saves\svlabig\svlabig%i.sav" int1
    IF NOT DOES_FILE_EXIST $int2
        OPEN_FILE $int2 FILE_MODE_WRITE_BINARY (int3)
        WRITE_TO_FILE int3 4 (iSavingFlags)
        CLOSE_FILE int3
    ENDIF
    OPEN_FILE $int2 FILE_MODE_READ_BINARY (int3)
    READ_FROM_FILE int3 4 (iSavingFlags)
    CLOSE_FILE int3
    FREE_MEMORY int2

    // mulholland
    iPropertyPrice[0] = 100000

    fBuyPropertyPickupX[0] = 1497.125
    fBuyPropertyPickupY[0] = -694.366
    fBuyPropertyPickupZ[0] = 94.250

    fEnexX[0] = 1497.019
    fEnexY[0] = -688.077
    fEnexZ[0] = 95.563

    // richman
    iPropertyPrice[1] = 150000

    fBuyPropertyPickupX[1] = 255.719
    fBuyPropertyPickupY[1] = -1226.193
    fBuyPropertyPickupZ[1] = 74.360

    fEnexX[1] = 251.529
    fEnexY[1] = -1220.303
    fEnexZ[1] = 76.102

	GOSUB createPropertyStuffs

    GET_PLAYER_CHAR PLAYER1 scplayer

    // move player out of the pickup position to prevent the game showing save screen right at the beginning of a load.
    WHILE LOCATE_CHAR_DISTANCE_TO_COORDINATES scplayer 2311.345 -1140.883 1054.0 2.0
        WAIT 0
        SET_CHAR_COORDINATES scplayer 2311.622 -1138.807 1053.5
        SET_CHAR_HEADING scplayer 270.0
        RESTORE_CAMERA_JUMPCUT
    ENDWHILE

    // remove duplicate savegame pickup if exist
    WHILE GET_PICKUP_THIS_COORD 2311.345 -1140.883 1054.0 TRUE (pSavePickup)
    AND DOES_PICKUP_EXIST (pSavePickup)
        REMOVE_PICKUP (pSavePickup)
    ENDWHILE
    // create savegame pickup
    CREATE_PICKUP 1277 PICKUP_ONCE 2311.345 -1140.883 1054.0 (pSavePickup)
    SET_LOCAL_VAR_BIT_CONST iFlags flag_HasSavePickupBeenCreated

    WHILE TRUE
        WAIT 0
        GOSUB restoreStuffsAfterSaving
        REPEAT 2 int1
            IF DOES_PICKUP_EXIST pBuyPropertyPickup[int1]
                IF HAS_PICKUP_BEEN_COLLECTED pBuyPropertyPickup[int1]
                    REPORT_MISSION_AUDIO_EVENT_AT_POSITION fBuyPropertyPickupX[int1] fBuyPropertyPickupY[int1] fBuyPropertyPickupZ[int1] SOUND_PROPERTY_PURCHASED
                    WAIT 250
                    SET_FADING_COLOUR 0 0 1
                    SET_PLAYER_CONTROL PLAYER1 FALSE
                    SET_EVERYONE_IGNORE_PLAYER PLAYER1 TRUE
			        SWITCH_WIDESCREEN TRUE
                    SWITCH int1
                        CASE 0
                            SET_FIXED_CAMERA_POSITION 1477.095 -714.565 105.034 0.0 0.0 0.0
                            POINT_CAMERA_AT_POINT 1477.681 -713.776 104.851 JUMP_CUT
                        BREAK
                        CASE 1
                            SET_FIXED_CAMERA_POSITION 257.895 -1251.221 85.560 0.0 0.0 0.0
                            POINT_CAMERA_AT_POINT 257.645 -1250.264 85.414 JUMP_CUT
                        BREAK
                    ENDSWITCH
                    REMOVE_BLIP pPropertyBlip[int1]
                    pPropertyBlip[int1] = 0
                    ADD_SHORT_RANGE_SPRITE_BLIP_FOR_CONTACT_POINT fEnexX[int1] fEnexY[int1] fEnexZ[int1] RADAR_SPRITE_SAVEHOUSE pPropertyBlip[int1]
			        CHANGE_BLIP_DISPLAY pPropertyBlip[int1] BLIP_ONLY
                    SET_CLOSEST_ENTRY_EXIT_FLAG fEnexX[int1] fEnexY[int1] 10.0 ENTRYEXITS_FLAG_ENABLED TRUE
                    INCREMENT_INT_STAT PROPERTY_BUDGET iPropertyPrice[int1]
                    SET_LOCAL_VAR_BIT_LVAR iSavingFlags int1
                    PRINT_BIG BUYPRO 5000 2
                    PLAY_MISSION_PASSED_TUNE 2
                    WAIT 5000
                    CLEAR_PRINTS
                    SET_CAMERA_BEHIND_PLAYER
                    RESTORE_CAMERA_JUMPCUT
                    SET_PLAYER_CONTROL PLAYER1 TRUE
                    SET_EVERYONE_IGNORE_PLAYER PLAYER1 FALSE
                    SWITCH_WIDESCREEN FALSE
                ENDIF
            ENDIF
        ENDREPEAT
        IF NOT IS_ON_MISSION
            IF NOT IS_LOCAL_VAR_BIT_SET_CONST iFlags flag_HasSavePickupBeenCreated
                CREATE_PICKUP 1277 PICKUP_ONCE 2311.345 -1140.883 1054.0 (pSavePickup)
                SET_LOCAL_VAR_BIT_CONST iFlags flag_HasSavePickupBeenCreated
            ENDIF
            IF HAS_PICKUP_BEEN_COLLECTED pSavePickup
	            //SET_ON_MISSION TRUE
	            SET_PLAYER_CONTROL PLAYER1 FALSE
	            ACTIVATE_SAVE_MENU //THE GAME SAVES/RE-LOADS HERE!!!!!
	            WHILE NOT HAS_SAVE_GAME_FINISHED
	            	WAIT 0
	            ENDWHILE
	            SET_FADING_COLOUR 0 0 0
	            DO_FADE 1000 FADE_OUT
                CREATE_PICKUP 1277 PICKUP_ONCE 2311.345 -1140.883 1054.0 (pSavePickup)
                CLEAR_AREA 2311.622 -1138.807 1053.0 1.0 TRUE
			    SET_CHAR_COORDINATES scplayer 2311.622 -1138.807 1053.0
			    SET_CHAR_HEADING scplayer 270.0
			    WAIT 0
			    DO_FADE 1000 FADE_IN
			    RESTORE_CAMERA_JUMPCUT
	            SET_CAMERA_BEHIND_PLAYER
	            SET_PLAYER_CONTROL PLAYER1 TRUE
	            //SET_ON_MISSION FALSE
            ENDIF
        ELSE
            IF IS_LOCAL_VAR_BIT_SET_CONST iFlags flag_HasSavePickupBeenCreated
                REMOVE_PICKUP (pSavePickup)
                CLEAR_LOCAL_VAR_BIT_CONST iFlags flag_HasSavePickupBeenCreated
            ENDIF
        ENDIF
    ENDWHILE

    TERMINATE_THIS_CUSTOM_SCRIPT

createPropertyStuffs:
    REPEAT 2 int1
        IF NOT IS_LOCAL_VAR_BIT_SET_LVAR iSavingFlags int1
            CREATE_FORSALE_PROPERTY_PICKUP fBuyPropertyPickupX[int1] fBuyPropertyPickupY[int1] fBuyPropertyPickupZ[int1] iPropertyPrice[int1] PROP_3 pBuyPropertyPickup[int1]
	        ADD_SHORT_RANGE_SPRITE_BLIP_FOR_CONTACT_POINT fBuyPropertyPickupX[int1] fBuyPropertyPickupY[int1] fBuyPropertyPickupZ[int1] RADAR_SPRITE_PROPERTY_GREEN pPropertyBlip[int1]
	        CHANGE_BLIP_DISPLAY pPropertyBlip[int1] BLIP_ONLY
            SET_CLOSEST_ENTRY_EXIT_FLAG fEnexX[int1] fEnexY[int1] 10.0 ENTRYEXITS_FLAG_ENABLED FALSE
        ELSE
			ADD_SHORT_RANGE_SPRITE_BLIP_FOR_CONTACT_POINT fEnexX[int1] fEnexY[int1] fEnexZ[int1] RADAR_SPRITE_SAVEHOUSE pPropertyBlip[int1]
			CHANGE_BLIP_DISPLAY pPropertyBlip[int1] BLIP_ONLY
            SET_CLOSEST_ENTRY_EXIT_FLAG fEnexX[int1] fEnexY[int1] 10.0 ENTRYEXITS_FLAG_ENABLED TRUE
            pBuyPropertyPickup[int1] = 0
        ENDIF
    ENDREPEAT
    RETURN

removeStuffsBeforeSavingAndUpdateSaveFile:
    REPEAT 2 int1
        IF DOES_PICKUP_EXIST pBuyPropertyPickup[int1]
            REMOVE_PICKUP pBuyPropertyPickup[int1]
            pBuyPropertyPickup[int1] = 0
        ENDIF
        IF DOES_BLIP_EXIST pPropertyBlip[int1]
            REMOVE_BLIP pPropertyBlip[int1]
        ENDIF
    ENDREPEAT
    GET_CURRENT_SAVE_SLOT (int1)
    ALLOCATE_MEMORY 128 int2
    STRING_FORMAT int2 "cleo\cleo_saves\svlabig\svlabig%i.sav" int1
    OPEN_FILE $int2 FILE_MODE_WRITE_BINARY (int3)
    WRITE_TO_FILE int3 4 (iSavingFlags)
    CLOSE_FILE int3
    FREE_MEMORY int2
    SET_LOCAL_VAR_BIT_CONST iFlags flag_JustSavingAGame
    RETURN_SCRIPT_EVENT

restoreStuffsAfterSaving:
    IF IS_LOCAL_VAR_BIT_SET_CONST iFlags flag_JustSavingAGame
        GOSUB createPropertyStuffs
        CLEAR_LOCAL_VAR_BIT_CONST iFlags flag_JustSavingAGame
    ENDIF
    RETURN
}
SCRIPT_END