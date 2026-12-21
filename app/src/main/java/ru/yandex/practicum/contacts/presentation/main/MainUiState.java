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
    @NonNull
    public MainUiState copy() {
        final MainUiState copy = new MainUiState();
        copy.setSearchVisibility(isSearchVisibility());
        copy.setResetSearchButtonVisibility(isResetSearchButtonVisibility());
        copy.setActions(getActions().copy());
        copy.setMenuBadges(getMenuBadges().copy());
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
            copy.setFinishActivity(new Action<>(getFinishActivity().getData()));
            copy.setShowSortTypeDialog(new Action<>(getShowSortTypeDialog().getData()));
            copy.setShowFilterContactTypeDialog(new Action<>(getShowFilterContactTypeDialog().getData()));
            return copy;
        }

        public void clear() {
            getFinishActivity().setData(false);
            getShowSortTypeDialog().setData(null);
            getShowFilterContactTypeDialog().setData(Collections.emptySet());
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
            copy.setSort(getSort() == null ? null : new MenuBadge(getSort().getValue()));
            copy.setFilter(getFilter() == null ? null : new MenuBadge(getFilter().getValue()));
            copy.setSearch(getSearch() == null ? null : new MenuBadge(getSearch().getValue()));
            return copy;
        }
    }

    static class MenuBadge {

        public int value;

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
