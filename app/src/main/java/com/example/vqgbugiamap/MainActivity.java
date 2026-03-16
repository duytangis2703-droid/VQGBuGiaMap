package com.example.vqgbugiamap;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.example.vqgbugiamap.databinding.ActivityMainBinding;
import com.example.vqgbugiamap.home.homeFragment;
import com.example.vqgbugiamap.know.knowFragment;
import com.example.vqgbugiamap.suggest.suggestFragment;

public class MainActivity extends AppCompatActivity {

    ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        replaceFragment(new homeFragment());

        binding.bottomNavigationView.setOnItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.explore) {
                replaceFragment(new homeFragment());

            } else if (id == R.id.home) {
                replaceFragment(new suggestFragment());

            } else if (id == R.id.learning) {
                replaceFragment(new learningFragment());
            }
            else if (id == R.id.know) {
                replaceFragment(new knowFragment());
            }

            return true;

        });
        }

    private void replaceFragment(Fragment fragment){
            FragmentManager fragmentManager = getSupportFragmentManager();
            FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
            fragmentTransaction.replace(R.id.frame_layout,fragment);
            fragmentTransaction.commit();
}
        }
