package ru.yandex.practicum.contacts.presentation.main;

import java.util.Collections;
import java.util.Set;

import ru.yandex.practicum.contacts.model.ContactType;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

class MainUiState {

    private boolean searchVisibility = false;
    private boolean resetSearchButtonVisibility = false;

    private Actions actions = new Actions();
    private MenuBadges menuBadges = new MenuBadges();

    public boolean isSearchVisibility() {
        return searchVisibility;
    }

    public void setSearchVisibility(boolean searchVisibility) {
        this.searchVisibility = searchVisibility;
    }

    public boolean isResetSearchButtonVisibility() {
        return resetSearchButtonVisibility;
    }

    public void setResetSearchButtonVisibility(boolean resetSearchButtonVisibility) {
        this.resetSearchButtonVisibility = resetSearchButtonVisibility;
    }

    public Actions getActions() {
        return actions;
    }

    public void setActions(Actions actions) {
        this.actions = actions;
    }

    public MenuBadges getMenuBadges() {
        return menuBadges;
    }

    public void setMenuBadges(MenuBadges menuBadges) {
        this.menuBadges = menuBadges;
    }

    @NonNull
    public MainUiState copy() {
        final MainUiState copy = new MainUiState();
        copy.searchVisibility = searchVisibility;
        copy.resetSearchButtonVisibility = resetSearchButtonVisibility;
        copy.actions = actions.copy();
        copy.menuBadges = menuBadges.copy();
        return copy;
    }

    static class Actions {

        private Action<Boolean> finishActivity = new Action<>(false);
        private Action<String> showSortTypeDialog = new Action<>(null);
        private Action<Set<ContactType>> showFilterContactTypeDialog = new Action<>(Collections.emptySet());

        public Action<Boolean> getFinishActivity() {
            return finishActivity;
        }

        public void setFinishActivity(Action<Boolean> finishActivity) {
            this.finishActivity = finishActivity;
        }

        public Action<String> getShowSortTypeDialog() {
            return showSortTypeDialog;
        }

        public void setShowSortTypeDialog(Action<String> showSortTypeDialog) {
            this.showSortTypeDialog = showSortTypeDialog;
        }

        public Action<Set<ContactType>> getShowFilterContactTypeDialog() {
            return showFilterContactTypeDialog;
        }

        public void setShowFilterContactTypeDialog(Action<Set<ContactType>> showFilterContactTypeDialog) {
            this.showFilterContactTypeDialog = showFilterContactTypeDialog;
        }

        @NonNull
        public Actions copy() {
            final Actions copy = new Actions();
            copy.finishActivity = new Action<>(finishActivity.data);
            copy.showSortTypeDialog = new Action<>(showSortTypeDialog.data);
            copy.showFilterContactTypeDialog = new Action<>(showFilterContactTypeDialog.data);
            return copy;
        }

        public void clear() {
            finishActivity.data = false;
            showSortTypeDialog.data = null;
            showFilterContactTypeDialog.data = Collections.emptySet();
        }
    }

    static class Action<T> {

        @Nullable
        private T data;

        public Action(@Nullable T value) {
            this.data = value;
        }

        @Nullable
        public T getData() {
            return data;
        }

        public void setData(@Nullable T data) {
            this.data = data;
        }
    }

    static class MenuBadges {

        @Nullable
        private MenuBadge sort = null;
        @Nullable
        private MenuBadge filter = null;
        @Nullable
        private MenuBadge search = null;

        @Nullable
        public MenuBadge getSort() {
            return sort;
        }

        public void setSort(@Nullable MenuBadge sort) {
            this.sort = sort;
        }

        @Nullable
        public MenuBadge getFilter() {
            return filter;
        }

        public void setFilter(@Nullable MenuBadge filter) {
            this.filter = filter;
        }

        @Nullable
        public MenuBadge getSearch() {
            return search;
        }

        public void setSearch(@Nullable MenuBadge search) {
            this.search = search;
        }

        public MenuBadges copy() {
            final MenuBadges copy = new MenuBadges();
            copy.sort = sort == null ? null : new MenuBadge(sort.value);
            copy.filter = filter == null ? null : new MenuBadge(filter.value);
            copy.search = search == null ? null : new MenuBadge(search.value);
            return copy;
        }
    }

    static class MenuBadge {

        private int value;

        public MenuBadge(int value) {
            this.value = value;
        }

        public int getValue() {
            return value;
        }

        public void setValue(int value) {
            this.value = value;
        }
    }
}