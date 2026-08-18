/*
 * Developed by Anton Wise, Android Developer. 2026
 * Ultra-lightweight shortcut to launch the native Android Files manager.
 * Optimized for Google Play Store.
 */

package com.example.myapplication;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        overridePendingTransition(0, 0);
        super.onCreate(savedInstanceState);

        // Check for specific shortcut actions
        Intent intent = getIntent();
        if (intent != null && "open_storage_settings".equals(intent.getStringExtra("action"))) {
            openStorageSettings();
            finish();
            overridePendingTransition(0, 0);
            return;
        }

        // Default: Launch the native files interface
        if (launchNativeFiles()) {
            finish();
            overridePendingTransition(0, 0);
        } else {
            showErrorAndExit();
        }
    }

    /**
     * Opens the system storage settings page.
     */
    private void openStorageSettings() {
        try {
            Intent intent = new Intent(Settings.ACTION_INTERNAL_STORAGE_SETTINGS);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
        } catch (Exception e) {
            launchNativeFiles(); // Fallback if settings page fails
        }
    }

    private boolean launchNativeFiles() {
        try {
            Intent incomingIntent = getIntent();
            Intent targetIntent;

            if (incomingIntent != null && (Intent.ACTION_GET_CONTENT.equals(incomingIntent.getAction()) || 
                "android.intent.action.OPEN_DOCUMENT".equals(incomingIntent.getAction()))) {
                
                targetIntent = new Intent(incomingIntent.getAction());
                targetIntent.setType(incomingIntent.getType());
                targetIntent.addCategory(Intent.CATEGORY_OPENABLE);
                if (incomingIntent.getCategories() != null) {
                    for (String category : incomingIntent.getCategories()) {
                        targetIntent.addCategory(category);
                    }
                }
                targetIntent.setPackage("com.google.android.documentsui");
            } else {
                targetIntent = new Intent(Intent.ACTION_MAIN);
                targetIntent.setClassName("com.google.android.documentsui", "com.android.documentsui.files.FilesActivity");
            }

            targetIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | 
                                 Intent.FLAG_ACTIVITY_REORDER_TO_FRONT |
                                 Intent.FLAG_ACTIVITY_SINGLE_TOP |
                                 Intent.FLAG_ACTIVITY_NO_ANIMATION);
            
            startActivity(targetIntent);
            return true;
        } catch (Exception e) {
            try {
                Intent backupIntent = new Intent("android.provider.action.BROWSE_DOCUMENT_ROOT");
                backupIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | 
                                     Intent.FLAG_ACTIVITY_REORDER_TO_FRONT |
                                     Intent.FLAG_ACTIVITY_NO_ANIMATION);
                startActivity(backupIntent);
                return true;
            } catch (Exception e2) {
                return false;
            }
        }
    }

    private void showErrorAndExit() {
        new AlertDialog.Builder(this)
            .setTitle(R.string.error_title)
            .setMessage(R.string.error_message)
            .setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    finish();
                }
            })
            .setCancelable(false)
            .show();
    }
}
